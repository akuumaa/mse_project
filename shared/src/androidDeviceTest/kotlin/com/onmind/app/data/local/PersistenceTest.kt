package com.onmind.app.data.local

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.onmind.app.data.repository.ExampleRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import java.util.UUID

@RunWith(AndroidJUnit4::class)
class PersistenceTest {

    @Test
    fun dataPersistsAfterReopeningDatabase() = runBlocking {
        val context = InstrumentationRegistry
            .getInstrumentation()
            .targetContext

        val databaseName = "test_${UUID.randomUUID()}.db"
        val expectedValue = "Persistence test"

        try {
            val database = getRoomDatabase(
                getDatabaseBuilder(context, databaseName)
            )

            val id = try {
                val repository = ExampleRepository(
                    database.exampleDao()
                )

                val insertedId = repository.insert(expectedValue)
                val entity = repository.getById(insertedId)

                assertEquals(expectedValue, entity?.value)

                insertedId
            } finally {
                database.close()
            }

            val reopenedDatabase = getRoomDatabase(
                getDatabaseBuilder(context, databaseName)
            )

            try {
                val repository = ExampleRepository(
                    reopenedDatabase.exampleDao()
                )

                val entity = repository.getById(id)

                assertEquals(expectedValue, entity?.value)
            } finally {
                reopenedDatabase.close()
            }

        } finally {
            context.deleteDatabase(databaseName)
        }
    }
}