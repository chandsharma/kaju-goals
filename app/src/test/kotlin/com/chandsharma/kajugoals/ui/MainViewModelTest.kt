package com.chandsharma.kajugoals.ui

import android.content.Intent
import com.chandsharma.kajugoals.data.sync.DriveAuthorizationOutcome
import com.chandsharma.kajugoals.data.sync.DriveSyncCoordinator
import com.chandsharma.kajugoals.data.sync.SyncPhase
import com.chandsharma.kajugoals.data.sync.SyncUiState
import com.chandsharma.kajugoals.domain.model.Goal
import com.chandsharma.kajugoals.domain.model.GoalDraft
import com.chandsharma.kajugoals.domain.model.GoalMetricType
import com.chandsharma.kajugoals.domain.model.GoalStatus
import com.chandsharma.kajugoals.domain.model.ProgressRecord
import com.chandsharma.kajugoals.domain.repository.GoalRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun changingFilter_exposesOnlyMatchingGoals() = runTest {
        val repository = FakeGoalRepository(
            listOf(
                goal("active", GoalStatus.ACTIVE),
                goal("paused", GoalStatus.PAUSED),
            ),
        )
        val viewModel = MainViewModel(repository)
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.uiState.collect()
        }

        viewModel.setFilter(GoalFilter.PAUSED)
        advanceUntilIdle()

        assertEquals(listOf("paused"), viewModel.uiState.value.visibleGoals.map(Goal::id))
    }

    @Test
    fun deletingDriveBackup_removesRemoteCopyAndDisconnectsWithoutTouchingGoals() = runTest {
        val repository = FakeGoalRepository(listOf(goal("kept", GoalStatus.ACTIVE)))
        val coordinator = FakeDriveSyncCoordinator()
        val viewModel = MainViewModel(repository, coordinator)
        val events = mutableListOf<MainEvent>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.events.collect(events::add)
        }
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.uiState.collect()
        }

        viewModel.deleteDriveBackup()
        advanceUntilIdle()

        assertEquals("access-token", coordinator.deletedWithToken)
        assertEquals(SyncPhase.DISCONNECTED, coordinator.state.value.phase)
        assertEquals(listOf("kept"), viewModel.uiState.value.allGoals.map(Goal::id))
        assertTrue(
            events.contains(MainEvent.Message("Drive backup deleted. Local data was kept.")),
        )
    }

    private fun goal(id: String, status: GoalStatus) = Goal(
        id = id,
        title = id,
        metricType = GoalMetricType.COUNT,
        targetValue = 10,
        currentValue = 0,
        unitLabel = "sessions",
        status = status,
        createdAt = 1,
        updatedAt = 1,
        lastProgressAt = null,
    )
}

private class FakeDriveSyncCoordinator : DriveSyncCoordinator {
    private val mutableState = MutableStateFlow(
        SyncUiState(phase = SyncPhase.IDLE, isConnected = true),
    )
    override val state = mutableState
    var deletedWithToken: String? = null

    override fun requestBackgroundSync() = Unit
    override fun markConnecting() {
        mutableState.value = mutableState.value.copy(phase = SyncPhase.CONNECTING)
    }
    override fun markSyncing() {
        mutableState.value = mutableState.value.copy(phase = SyncPhase.SYNCING)
    }
    override fun markConnected() {
        mutableState.value = mutableState.value.copy(phase = SyncPhase.IDLE, isConnected = true)
    }
    override fun disconnect() {
        mutableState.value = SyncUiState()
    }
    override fun markSynced(atMillis: Long) {
        mutableState.value = SyncUiState(
            phase = SyncPhase.IDLE,
            isConnected = true,
            lastSyncedAt = atMillis,
        )
    }
    override fun markError(message: String) {
        mutableState.value = mutableState.value.copy(phase = SyncPhase.ERROR, message = message)
    }
    override suspend fun requestAccess() = DriveAuthorizationOutcome.Ready("access-token")
    override fun resultFromIntent(intent: Intent?) = DriveAuthorizationOutcome.Ready("access-token")
    override suspend fun sync(accessToken: String) = Unit
    override suspend fun deleteRemoteSnapshots(accessToken: String) {
        deletedWithToken = accessToken
    }
}

private class FakeGoalRepository(initialGoals: List<Goal>) : GoalRepository {
    private val goals = MutableStateFlow(initialGoals)
    private val progress = MutableStateFlow<List<ProgressRecord>>(emptyList())

    override fun observeGoals(): Flow<List<Goal>> = goals

    override fun observeRecentProgress(limit: Int): Flow<List<ProgressRecord>> = progress

    override suspend fun createGoal(draft: GoalDraft): String = "created"

    override suspend fun updateGoal(goalId: String, draft: GoalDraft) = Unit

    override suspend fun logProgress(
        goalId: String,
        delta: Long,
        note: String?,
        occurredAt: Long?,
    ): String = "entry"

    override suspend fun updateProgress(entryId: String, delta: Long, note: String?, occurredAt: Long) = Unit

    override suspend fun deleteProgress(entryId: String) = Unit

    override suspend fun setGoalStatus(goalId: String, status: GoalStatus) = Unit

    override suspend fun setGoalPinned(goalId: String, isPinned: Boolean) = Unit
}
