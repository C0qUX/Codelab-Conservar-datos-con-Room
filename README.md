# Conservar datos con Room · Inventory App

**Autor:** Jork Lucas · [C0qUX](https://github.com/C0qUX)  
**Asignatura:** Aplicaciones móviles nativas  
**Fecha:** 2 de diciembre de 2026

Implementación del codelab oficial [Cómo conservar datos con Room](https://developer.android.com/codelabs/basic-android-kotlin-compose-persisting-data-room?hl=es-419), a partir de la rama starter de [Inventory App](https://github.com/google-developer-training/basic-android-kotlin-compose-training-inventory-app/tree/starter).

## Funcionalidad implementada

- Dependencias Room 2.6.0 y KSP 2.1.0-1.0.29.
- Entidad Item con clave primaria autogenerada y tabla items.
- ItemDao con inserción, actualización, borrado y consultas observables mediante Flow.
- InventoryDatabase singleton con base persistente item_database.
- ItemsRepository y OfflineItemsRepository, conectados con AppDataContainer.
- ItemEntryViewModel con validación y guardado suspendido.
- Botón Save que guarda mediante una corrutina y vuelve a Inventory.

El alcance corresponde a este codelab: la pantalla principal sigue vacía después de guardar. La visualización de la lista y las pantallas de edición/venta pertenecen al siguiente codelab. Los registros sí se guardan y se verifican consultando la base de datos.

## Ejecutar

1. Abrir el proyecto en Android Studio y sincronizar Gradle.
2. Utilizar JDK 17 y Android SDK 35. No se necesita servidor ni conexión a Internet para guardar datos.
3. Ejecutar en un dispositivo o emulador con API 26 o superior.
4. Pulsar +, completar nombre, precio y cantidad, y pulsar Save.

Compilar APK: ./gradlew assembleDebug  
Pruebas instrumentadas: ./gradlew connectedDebugAndroidTest

## Verificación y evidencias

RoomEvidenceTest comprueba inserción, actualización, borrado y persistencia al cerrar y abrir la base de datos. También recorre el formulario, verifica el estado de Save y guarda dos productos: Keyboard (49.99, 12) y Mouse (25.50, 8).

El informe PDF, las capturas reales y el resultado de la verificación se encuentran en docs/.

## Créditos

Código base de Google / Android Open Source Project, con su licencia Apache 2.0 conservada. Implementación académica del codelab en la cuenta C0qUX. El PDF del compañero se usó como referencia de estructura; las evidencias se obtienen de esta ejecución.
