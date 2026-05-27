package com.example.neuralhealth

import android.content.Context
import androidx.health.connect.client.HealthConnectClient
import io.mockk.*
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.Instant

class HealthConnectManagerTest {

    private val context: Context = mockk(relaxed = true)

    @Before
    fun setup() {
        mockkObject(HealthConnectClient.Companion)
    }

    @After
    fun teardown() {
        unmockkAll()
    }

    @Test
    fun `readDailySteps returns 0 when SDK is unavailable`() = runTest {
        every { HealthConnectClient.getSdkStatus(context) } returns HealthConnectClient.SDK_UNAVAILABLE

        val manager = HealthConnectManager(context)
        val steps = manager.readDailySteps()

        assertEquals(0L, steps)
    }

    @Test
    fun `readDailySteps returns 0 when exception occurs`() = runTest {
        every { HealthConnectClient.getSdkStatus(context) } returns HealthConnectClient.SDK_AVAILABLE

        val client: HealthConnectClient = mockk()
        every { HealthConnectClient.getOrCreate(context) } returns client

        coEvery { client.aggregate(any()) } throws RuntimeException("Network error")

        val manager = HealthConnectManager(context)
        val steps = manager.readDailySteps()

        assertEquals(0L, steps)
    }
}
