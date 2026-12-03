package com.example.inventory

import android.graphics.Bitmap
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.room.Room
import com.example.inventory.data.*
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.File

@RunWith(AndroidJUnit4::class)
class RoomEvidenceTest {
    @get:Rule val compose = createAndroidComposeRule<MainActivity>()
    private fun capture(name: String) {
        compose.waitForIdle()
        androidx.test.espresso.Espresso.closeSoftKeyboard()
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()
        // Wait for the emulator compositor to finish the screen transition.
        Thread.sleep(500)
        val instrumentation = InstrumentationRegistry.getInstrumentation()
        val file = File(instrumentation.targetContext.getExternalFilesDir(null), name)
        instrumentation.uiAutomation.takeScreenshot().let { bitmap ->
            file.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
            bitmap.recycle()
        }
    }
    @Test fun saveTwoItemsAndVerifyDatabase() = runBlocking {
        InventoryDatabase.getDatabase(InstrumentationRegistry.getInstrumentation().targetContext).clearAllTables()
        capture("01_inventory.png")
        compose.onNodeWithContentDescription("Add Item").performClick()
        compose.onNodeWithText("Save").assertIsNotEnabled()
        capture("02_empty_form.png")
        val fields = compose.onAllNodes(hasSetTextAction())
        fields[0].performTextInput("Keyboard")
        fields[1].performTextInput("49.99")
        fields[2].performTextInput("12")
        compose.onNodeWithText("Save").assertIsEnabled()
        capture("03_keyboard.png")
        compose.onNodeWithText("Save").performClick()
        compose.waitUntil(5000) { compose.onAllNodesWithContentDescription("Add Item").fetchSemanticsNodes().isNotEmpty() }
        compose.onNodeWithContentDescription("Add Item").assertExists()
        capture("04_saved.png")
        compose.onNodeWithContentDescription("Add Item").performClick()
        fields[0].performTextInput("Mouse")
        fields[1].performTextInput("25.50")
        fields[2].performTextInput("8")
        capture("05_mouse.png")
        compose.onNodeWithText("Save").performClick()
        compose.waitUntil(5000) { compose.onAllNodesWithContentDescription("Add Item").fetchSemanticsNodes().isNotEmpty() }
        compose.waitForIdle()
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val reopened = Room.databaseBuilder(context, InventoryDatabase::class.java, "item_database").build()
        try {
            val items = reopened.itemDao().getAllItems().first()
            assertEquals(2, items.size)
            assertEquals("Keyboard", items[0].name)
            assertEquals(49.99, items[0].price, 0.001)
            assertEquals(12, items[0].quantity)
            assertEquals("Mouse", items[1].name)
            assertEquals(8, items[1].quantity)
        } finally { reopened.close() }
    }

    @Test fun daoCrudAndPersistence() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "dao_test.db"
        context.deleteDatabase(name)
        var database = Room.databaseBuilder(context, InventoryDatabase::class.java, name).build()
        database.itemDao().insert(Item(name="Persistente", price=10.0, quantity=3))
        val saved = database.itemDao().getAllItems().first().single()
        database.close()
        database = Room.databaseBuilder(context, InventoryDatabase::class.java, name).build()
        try {
            assertEquals(saved, database.itemDao().getItem(saved.id).first())
            database.itemDao().update(saved.copy(quantity=5))
            assertEquals(5, database.itemDao().getItem(saved.id).first()!!.quantity)
            database.itemDao().delete(saved)
            assertTrue(database.itemDao().getAllItems().first().isEmpty())
        } finally { database.close(); context.deleteDatabase(name) }
    }
}
