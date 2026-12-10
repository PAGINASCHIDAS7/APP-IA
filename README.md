# G0DM0D3 para Android (APK)

Repositorio preparado para subir a GitHub y compilar automáticamente una aplicación Android instalable.

## Descargar el APK desde GitHub

1. Sube **todo el contenido de esta carpeta** a un repositorio nuevo de GitHub. No subas el ZIP dentro del repositorio: descomprímelo primero.
2. En GitHub abre la pestaña **Actions**.
3. Selecciona **Build G0DM0D3 Android APK**.
4. Pulsa **Run workflow** y confirma con el botón verde.
5. Cuando termine correctamente, entra al resultado de la ejecución y baja el artefacto **G0DM0D3-Android-APK**.
6. Descomprime el artefacto y encontrarás `G0DM0D3-Android.apk`. Pásalo al teléfono e instálalo.

También se ejecuta automáticamente al subir cambios a `main` o `master`. Para publicar el APK en la sección **Releases**, crea y sube una etiqueta como `v1.0.0`; el flujo compilará y adjuntará el APK a esa publicación.

## Qué contiene

- `app/`: proyecto Android nativo que muestra G0DM0D3 en una WebView local, con icono, selector de archivos, portapapeles y guardado de descargas.
- `app/src/main/assets/index.html`: interfaz independiente original adaptada para los puentes nativos de Android.
- `source-original/`: copia del código fuente completo incluido en el ZIP original (frontend Next.js, APIs y documentación), conservada en el repositorio.
- `.github/workflows/android-apk.yml`: compilación automática del APK en GitHub Actions.

## Funciones de IA

La interfaz Android empaquetada es la versión independiente `index.html`. Incluye los flujos y modos que esa interfaz implementa y permite configurar proveedores compatibles como OpenRouter, Venice AI y modelos locales OpenAI-compatible. Para usar proveedores en la nube se necesita Internet y una clave API propia; el APK no incluye claves ni saldo de proveedores.

**Alcance importante:** el ZIP original también trae una interfaz alternativa Next.js y servidores Node/Express en `source-original/`. Esos servidores no se ejecutan dentro del APK de esta versión ni se despliegan automáticamente con este flujo. El APK usa la interfaz independiente descrita arriba; no se debe asumir que todos los endpoints opcionales del backend estén activos en Android.

## Requisitos de compilación en GitHub

GitHub Actions instala Java 17, Android SDK 35 y Gradle 8.9 automáticamente. No necesitas instalar Android Studio en tu computador para obtener el APK desde GitHub.

El flujo genera un APK **debug firmado automáticamente para pruebas e instalación directa**. Es apropiado para probarlo o distribuirlo de forma privada; para publicar en Google Play se debe configurar una firma de lanzamiento propia.

## Requisitos del teléfono

- Android 8.0 (API 26) o superior.
- Conexión a Internet para proveedores de IA en la nube.
- Para modelos locales, el teléfono debe poder alcanzar el servidor local en la red.

## Configurar los proveedores

Abre la aplicación y entra en **Settings → API Keys**. Introduce tu clave de OpenRouter o Venice, o configura un servidor local compatible. No publiques tus claves en GitHub ni las pegues en el código fuente.

## Licencia

El código original conserva su licencia AGPL-3.0. Consulta `LICENSE`, `source-original/TERMS.md` y `source-original/SECURITY.md`.
