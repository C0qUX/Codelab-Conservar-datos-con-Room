# Verificación de Inventory con Room

Fecha: 2 de diciembre de 2026 (Ecuador).

Entorno: JDK 17, Gradle 8.12, Android Gradle Plugin 8.8.0, Kotlin 2.1.0, Room 2.6.0. Emulador Pixel_6_API_31 (Android 12, API 31).

## Resultados reales

- ./gradlew assembleDebug assembleDebugAndroidTest: BUILD SUCCESSFUL.
- APK y APK de pruebas instalados con adb install -r.
- adb shell am instrument -w -r com.example.inventory.test/androidx.test.runner.AndroidJUnitRunner: OK (2 tests).
- saveTwoItemsAndVerifyDatabase: Save deshabilitado con campos vacíos; guardado de Keyboard y Mouse desde la interfaz; retorno a Inventory; consulta de una conexión independiente a item_database para comprobar valores persistidos.
- daoCrudAndPersistence: inserción, cierre y reapertura de base en disco, consulta por ID, actualización y borrado.

Durante la verificación se hizo explícito Dispatchers.Main para ejecutar navigateBack después de guardar, garantizando que la navegación se efectúe en el hilo de la interfaz.

Capturas originales en capturas/. Salida completa de las pruebas en pruebas-instrumentadas.txt.

## Datos comprobados

| Producto | Precio | Cantidad |
| --- | --- | --- |
| Keyboard | 49.99 | 12 |
| Mouse | 25.50 | 8 |

La pantalla principal vacía es el alcance esperado de este primer codelab. No significa que el guardado haya fallado. La visualización y edición de la lista corresponden al siguiente codelab.
