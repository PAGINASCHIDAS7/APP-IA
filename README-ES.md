# G0DM0D3 Android 3.0.3 DEV — versión de pruebas

## Qué incluye
- Aplicación Android basada en WebView con interfaz adaptable a teléfono.
- Chat real mediante OpenRouter, Venice AI o un servidor local compatible con OpenAI (Ollama / LM Studio).
- Sin cuenta ni inicio de sesión de G0DM0D3. Para proveedores en la nube se necesita tu propia clave API.
- Selector de proveedor y botones para validar claves sin ejecutar inferencias ni consumir tokens.
- Conversaciones y configuración guardadas localmente.
- Workflow de GitHub Actions para compilar el APK.

## Cómo conectar una IA
1. Instala y abre G0DM0D3.
2. Abre Ajustes (icono de engranaje) → Conexión de IA.
3. Elige OpenRouter o Venice AI en Proveedor activo.
4. Pega la clave API correspondiente.
5. Pulsa Probar OpenRouter o Probar Venice. La comprobación usa un endpoint de estado y no genera una respuesta de modelo.
6. En Ajustes → General, elige el modelo que quieras utilizar.
7. Vuelve al chat y envía un mensaje. Las respuestas serán del modelo real.

OpenRouter: https://openrouter.ai/settings/keys
Venice: https://venice.ai/settings/api

## Conectar Ollama o LM Studio
- El teléfono y el computador deben estar en la misma red Wi-Fi.
- No uses `localhost` en el teléfono para llegar al computador. Usa la IP privada del computador, por ejemplo `http://192.168.1.50:11434/v1` para Ollama.
- Activa el acceso de red local/CORS en el servidor y escribe los IDs de modelos. Pulsa Probar y detectar modelos.

## No desinstales para actualizar
El servidor local usa un origen fijo `http://127.0.0.1:38765`, por lo que localStorage y las conversaciones se conservan si instalas una actualización sobre la misma app, con el mismo ID y firma.

### Firma de prueba estable (recomendado para futuras actualizaciones)
Para que los APK de distintas ejecuciones de GitHub Actions puedan instalarse encima del anterior sin desinstalar:
1. Ejecuta `CREAR-CLAVE-FIRMA.ps1` en Windows (requiere JDK 17 o Android Studio).
2. El script crea una clave local y copia su Base64 al portapapeles.
3. En GitHub abre Settings → Secrets and variables → Actions → New repository secret.
4. Crea los secretos `G0DM0D3_KEYSTORE_BASE64`, `G0DM0D3_KEYSTORE_PASSWORD`, `G0DM0D3_KEY_ALIAS` y `G0DM0D3_KEY_PASSWORD` con los valores que indica el script.
5. No subas el archivo `.jks` al repositorio. Conserva una copia segura de la clave y sus contraseñas.

Si instalaste una versión anterior firmada con otra clave temporal, Android puede exigir una desinstalación única al pasar a la nueva firma. Exporta antes tus conversaciones. Después de instalar la versión firmada con la clave estable, las futuras actualizaciones conservarán la instalación y sus datos.

## Compilar en GitHub
1. Sube el contenido de este proyecto a la raíz del repositorio (incluye `.github`, `app` y archivos Gradle).
2. Configura los secretos de firma anteriores antes de ejecutar Actions si quieres actualizaciones sin reinstalar.
3. Abre Actions → Build G0DM0D3 Android 3.0.3 DEV APK → Run workflow.
4. Descarga el artefacto `G0DM0D3-Android-3.0.3-DEV-APK`.

## Límites de seguridad
Esta es una versión personal de pruebas. Las claves API se usan desde el dispositivo y no se envían a un servidor G0DM0D3, pero el almacenamiento local no es un almacén hardware-backed de Android. No publiques ni compartas una instalación con tus claves configuradas. Para la versión comercial 4.0, conviene usar un backend propio para proteger credenciales y gestionar licencias.


## Edición de desarrollo
Esta edición no exige cuenta G0DM0D3 y no incluye enlaces de compra de la aplicación. Conserva los enlaces externos fuera de la app en la documentación si necesitas crear o administrar claves. Las claves API de los proveedores siguen siendo obligatorias para usar IA en la nube y sus cuotas/cargos siguen aplicando. Consulta `MODO-DESARROLLO-ES.md`.
