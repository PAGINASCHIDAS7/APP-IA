# Modelos locales en G0DM0D3 3.0

G0DM0D3 puede conectarse a un servidor local compatible con la API de OpenAI que exponga los endpoints `/v1/models` y `/v1/chat/completions`.

## Usar Ollama en el mismo equipo

1. Instala Ollama y descarga un modelo, por ejemplo:

   ```bash
   ollama pull qwen3:8b
   ollama serve
   ```

2. En G0DM0D3 abre **Ajustes → Claves API → Modelos locales**.
3. Si G0DM0D3 y Ollama están en el mismo equipo, usa `http://localhost:11434/v1`.
4. Pulsa **Probar y detectar modelos**.
5. Activa **Modo solo local** para bloquear las llamadas a OpenRouter y Venice y desactivar la telemetría de la aplicación.

## Conectar desde el teléfono a Ollama o LM Studio en un computador

1. Conecta el teléfono y el computador a la misma red Wi-Fi.
2. Averigua la dirección IP privada del computador (por ejemplo, `192.168.1.50`).
3. Configura Ollama o LM Studio para aceptar conexiones desde la red local y permite el puerto correspondiente en el firewall del computador.
4. En G0DM0D3 Android escribe la dirección del computador, por ejemplo `http://192.168.1.50:11434/v1` para Ollama o `http://192.168.1.50:1234/v1` para LM Studio.
5. Pulsa **Probar y detectar modelos**.

No uses `localhost` en el teléfono para llegar al computador: `localhost` apunta al propio teléfono. Usa la IP privada del computador. No expongas el servidor de modelos directamente a Internet.

## LM Studio

1. Carga un modelo en LM Studio.
2. Abre la pestaña **Developer / Desarrollador** y activa el servidor local.
3. Habilita el acceso desde la red local si vas a conectar un teléfono.
4. Usa `http://localhost:1234/v1` en el mismo computador o la IP privada del computador desde el teléfono.

## Solución de problemas

- **Error de conexión:** comprueba que el servidor esté iniciado, que ambos dispositivos estén en la misma Wi-Fi y que el firewall permita el puerto.
- **No aparecen modelos:** verifica que `GET <URL-base>/models` devuelva JSON compatible con OpenAI, por ejemplo `{ "data": [{ "id": "qwen3:8b" }] }`.
- **Respuestas lentas:** prueba con un solo modelo, desactiva la ronda de mejora o Respuesta Líquida y reduce el máximo de tokens.
- **Error CORS en navegador:** permite el origen desde el que se abre G0DM0D3. La aplicación Android usa su propio WebView local, pero el servidor debe aceptar conexiones desde la red.

## Privacidad

En modo solo local, G0DM0D3 no envía solicitudes de modelos a OpenRouter ni Venice y desactiva su telemetría. El servidor local que utilices podría conservar sus propios registros; revisa su configuración.
