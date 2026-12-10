# Guía rápida: generar G0DM0D3-Android.apk en GitHub

1. Descomprime `G0DM0D3-GitHub-APK.zip`.
2. Crea un repositorio nuevo en GitHub.
3. Sube los archivos y carpetas que están dentro de `G0DM0D3-GitHub-APK` (no subas el ZIP comprimido como único archivo).
4. Abre **Actions → Build G0DM0D3 Android APK → Run workflow**.
5. Espera a que el trabajo termine en verde.
6. Abre la ejecución y descarga **G0DM0D3-Android-APK** en la sección Artifacts.
7. Descomprime el artefacto y copia `G0DM0D3-Android.apk` a tu teléfono.

Si quieres que GitHub cree una publicación descargable en **Releases**, crea una etiqueta `v1.0.0` y súbela al repositorio. El flujo adjunta el APK a esa versión.

## Nota sobre el APK

Es un APK debug firmado automáticamente, instalable en Android 8.0 o superior. No es una compilación firmada para Google Play. La aplicación empaqueta la interfaz independiente `index.html`; las claves de OpenRouter/Venice son tuyas y se configuran dentro de Settings. El backend Node/Express y la interfaz Next.js alternativa se conservan en `source-original/`, pero no se ejecutan dentro de esta app Android.
