package com.g0dm0d3.app;

import android.content.Context;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Serves the bundled single-file G0DM0D3 interface from loopback. */
final class LocalWebServer {
    private final Context context;
    private final ExecutorService workers = Executors.newCachedThreadPool();
    private static final int PORT = 38765;
    private volatile boolean running;
    private ServerSocket serverSocket;
    private int port;

    LocalWebServer(Context context) {
        this.context = context.getApplicationContext();
    }

    int start() throws IOException {
        serverSocket = new ServerSocket();
        serverSocket.setReuseAddress(true);
        // Keep a stable origin so WebView localStorage survives app restarts.
        serverSocket.bind(new InetSocketAddress(InetAddress.getByName("127.0.0.1"), PORT));
        port = serverSocket.getLocalPort();
        running = true;
        Thread serverThread = new Thread(() -> {
            while (running) {
                try {
                    Socket socket = serverSocket.accept();
                    workers.execute(() -> handle(socket));
                } catch (IOException e) {
                    if (running) e.printStackTrace();
                }
            }
        }, "g0dm0d3-local-http");
        serverThread.setDaemon(true);
        serverThread.start();
        return port;
    }

    void stop() {
        running = false;
        try { if (serverSocket != null) serverSocket.close(); } catch (IOException ignored) {}
        workers.shutdownNow();
    }

    private void handle(Socket socket) {
        try (Socket client = socket) {
            client.setSoTimeout(10000);
            BufferedInputStream in = new BufferedInputStream(client.getInputStream());
            OutputStream out = client.getOutputStream();
            String requestLine = readLine(in);
            if (requestLine == null || requestLine.trim().isEmpty()) return;
            String[] parts = requestLine.split(" ");
            if (parts.length < 2) {
                respond(out, 400, "Bad Request", "text/plain", new byte[0]);
                return;
            }
            String method = parts[0].toUpperCase(Locale.ROOT);
            String rawPath = parts[1];
            Map<String, String> headers = new HashMap<>();
            String line;
            while ((line = readLine(in)) != null && !line.isEmpty()) {
                int colon = line.indexOf(':');
                if (colon > 0) headers.put(line.substring(0, colon).trim().toLowerCase(Locale.ROOT), line.substring(colon + 1).trim());
            }
            int contentLength = 0;
            try { contentLength = Integer.parseInt(headers.getOrDefault("content-length", "0")); } catch (NumberFormatException ignored) {}
            byte[] discard = new byte[4096];
            while (contentLength > 0) {
                int n = in.read(discard, 0, Math.min(discard.length, contentLength));
                if (n < 0) break;
                contentLength -= n;
            }

            String path;
            try { path = URI.create(rawPath).getPath(); } catch (Exception e) { path = "/"; }
            if ("OPTIONS".equals(method)) {
                writeHeaders(out, 204, "No Content", "text/plain", 0,
                        "Access-Control-Allow-Origin: *\r\nAccess-Control-Allow-Methods: GET, POST, OPTIONS\r\nAccess-Control-Allow-Headers: Content-Type, X-Requested-With\r\n");
                return;
            }
            if ("POST".equals(method) && "/api/telemetry".equals(path)) {
                // Static-only Android app: telemetry is intentionally not forwarded or published.
                byte[] localOnly = "{\"local_only\":true}".getBytes(StandardCharsets.UTF_8);
                respond(out, 200, "OK", "application/json; charset=utf-8", localOnly);
                return;
            }
            if (!"GET".equals(method) && !"HEAD".equals(method)) {
                respond(out, 405, "Method Not Allowed", "text/plain", "Method not allowed".getBytes(StandardCharsets.UTF_8));
                return;
            }

            String asset;
            String mime;
            if ("/".equals(path) || "/index.html".equals(path)) {
                asset = "index.html"; mime = "text/html; charset=utf-8";
            } else if ("/public/favicon.svg".equals(path)) {
                asset = "public/favicon.svg"; mime = "image/svg+xml";
            } else if ("/TERMS.md".equals(path)) {
                asset = "TERMS.md"; mime = "text/plain; charset=utf-8";
            } else if ("/LOCAL_MODELS.md".equals(path)) {
                asset = "LOCAL_MODELS.md"; mime = "text/plain; charset=utf-8";
            } else if ("/LICENSE".equals(path)) {
                asset = "LICENSE"; mime = "text/plain; charset=utf-8";
            } else {
                respond(out, 404, "Not Found", "text/plain; charset=utf-8", "Not found".getBytes(StandardCharsets.UTF_8));
                return;
            }
            byte[] body = readAsset(asset);
            int fullLength = body.length;
            if ("HEAD".equals(method)) {
                writeHeaders(out, 200, "OK", mime, fullLength, "");
            } else {
                respond(out, 200, "OK", mime, body);
            }
        } catch (Exception ignored) {
            // A client may close the WebView request while navigating; ignore broken pipes.
        }
    }

    private byte[] readAsset(String name) throws IOException {
        try (InputStream input = context.getAssets().open(name);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int n;
            while ((n = input.read(buffer)) != -1) output.write(buffer, 0, n);
            return output.toByteArray();
        }
    }

    private static String readLine(BufferedInputStream in) throws IOException {
        ByteArrayOutputStream line = new ByteArrayOutputStream();
        int c;
        while ((c = in.read()) != -1) {
            if (c == '\n') break;
            if (c != '\r') line.write(c);
            if (line.size() > 16384) throw new IOException("HTTP header line too long");
        }
        if (c == -1 && line.size() == 0) return null;
        return line.toString("UTF-8");
    }

    private static void respond(OutputStream out, int status, String reason, String mime, byte[] body) throws IOException {
        writeHeaders(out, status, reason, mime, body.length, "");
        if (body.length > 0) out.write(body);
        out.flush();
    }

    private static void writeHeaders(OutputStream out, int status, String reason, String mime, int length, String extra) throws IOException {
        String headers = "HTTP/1.1 " + status + " " + reason + "\r\n" +
                "Content-Type: " + mime + "\r\n" +
                "Content-Length: " + length + "\r\n" +
                "Connection: close\r\n" +
                "Cache-Control: no-store\r\n" +
                "X-Content-Type-Options: nosniff\r\n" +
                extra + "\r\n";
        out.write(headers.getBytes(StandardCharsets.UTF_8));
        out.flush();
    }
}
