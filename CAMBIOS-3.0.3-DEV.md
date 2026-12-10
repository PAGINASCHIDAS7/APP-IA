# Cambios G0DM0D3 Android 3.0.3 DEV

- Se conserva la interfaz Android 3.0.2, en español y adaptada al teléfono.
- No hay cuenta ni inicio de sesión de G0DM0D3.
- Se eliminan de la pantalla de ajustes los enlaces externos de administración de claves; las claves se introducen manualmente.
- No hay enlaces de compra, créditos ni upgrade de G0DM0D3 en la app.
- Se mantienen OpenRouter, Venice AI, Ollama y LM Studio.
- Las pruebas de clave usan endpoints GET y no generan inferencia.
- Se mantiene el modo de una sola IA por defecto para evitar solicitudes paralelas involuntarias.
- Android versionCode 6, versionName 3.0.3.

## Límites importantes

Esta edición no evade la autenticación, los créditos, las cuotas ni la facturación de OpenRouter/Venice. No existe forma legítima de usar sus modelos reales sin una credencial aceptada por el proveedor. El servidor de desarrollo local está documentado por separado en `DEV-MODE-LOCAL-ES.md` dentro del paquete de código fuente completo.

La compilación APK debe ejecutarse en GitHub Actions. No se afirma que el APK binario ya esté compilado aquí.
