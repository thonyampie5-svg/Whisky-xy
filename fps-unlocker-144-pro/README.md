# FPS UNLOCKER 144 PRO

Aplicación Android independiente dentro del repositorio Whisky-xy.

## Funciones iniciales
- Detecta los modos de pantalla que Android expone al dispositivo.
- Muestra la frecuencia actual y los Hz admitidos por el panel.
- Permite solicitar un modo admitido mediante preferredDisplayModeId.
- No requiere root.

## Límites importantes
Android y el fabricante deciden qué modos se pueden utilizar. La app no puede crear frecuencias que el panel no soporte ni garantizar que un juego renderice a esa tasa. Shizuku no elimina límites físicos del hardware ni los límites internos de los juegos.

## Compilar
Desde esta carpeta, con JDK 17, Android SDK 35 y Gradle 8.9:

`gradle assembleDebug --no-daemon`

APK: `app/build/outputs/apk/debug/app-debug.apk`
