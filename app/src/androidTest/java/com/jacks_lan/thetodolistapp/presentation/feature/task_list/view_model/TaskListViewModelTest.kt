//package com.jacks_lan.thetodolistapp.presentation.feature.task_list.view_model
//
//import com.jacks_lan.thetodolistapp.domain.use_case.DeleteTaskUseCase
//import com.jacks_lan.thetodolistapp.domain.use_case.GetAllTasksUseCase
//import com.jacks_lan.thetodolistapp.presentation.feature.task_list.state.TaskListEffect
//import com.jacks_lan.thetodolistapp.presentation.feature.task_list.state.TaskListEvent
//import com.jacks_lan.thetodolistapp.presentation.feature.task_list.ui.TaskItem
//import com.jacks_lan.thetodolistapp.utils.MainDispatcherRule
//import junit.framework.TestCase.assertEquals
//import junit.framework.TestCase.assertFalse
//import junit.framework.TestCase.assertTrue
//import kotlinx.coroutines.ExperimentalCoroutinesApi
//import kotlinx.coroutines.flow.flowOf
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.test.advanceTimeBy
//import kotlinx.coroutines.test.advanceUntilIdle
//import kotlinx.coroutines.test.runTest
//import org.junit.Before
//import org.junit.Rule
//import org.junit.Test
//
//@OptIn(ExperimentalCoroutinesApi::class)
//private class TaskListViewModelTest {
//
//    @get:Rule
//    val mainDispatcherRule = MainDispatcherRule()
//
//    private lateinit var getAllTasksUseCase: GetAllTasksUseCase
//    private lateinit var deleteTaskUseCase: DeleteTaskUseCase
//    private lateinit var viewModel: TaskListViewModel
//
//    private val fakeTasks = listOf(
//        TaskItem(id = 1, title = "Task 1"),
//        Task(id = 2, title = "Task 2")
//    )
//
//    @Before
//    fun setup() {
//        getAllTasksUseCase = mock()
//        deleteTaskUseCase = mock()
//
//        whenever(getAllTasksUseCase())
//            .thenReturn(flowOf(fakeTasks))
//
//        viewModel = TaskListViewModel(
//            getAllTasksUseCase = getAllTasksUseCase,
//            deleteTaskUseCase = deleteTaskUseCase
//        )
//    }
//
//    @Test
//    fun `init should load tasks`() = runTest {
//        advanceTimeBy(1000) // delay in getAllTasks()
//        advanceUntilIdle
//
//        assertFalse(viewModel.uiState.isLoading)
//        assertEquals(fakeTasks, viewModel.uiState.tasks)
//    }
//
//    @Test
//    fun `deleteTask should call use case and reload tasks`() = runTest {
//        viewModel.onEvent(TaskListEvent.OnDeleteTaskClick(taskId = 1))
//
//        advanceTimeBy(1000)
//        advanceUntilIdle()
//
//        verify(deleteTaskUseCase).invoke(1)
//        verify(getAllTasksUseCase, atLeastOnce()).invoke()
//    }
//
//    @Test
//    fun `OnTaskClick should emit NavigateToTaskDetail effect`() = runTest {
//        val effects = mutableListOf<TaskListEffect>()
//
//        val job = launch {
//            viewModel.effect.collect {
//                effects.add(it)
//            }
//        }
//
//        viewModel.onEvent(TaskListEvent.OnTaskClick)
//        advanceUntilIdle()
//
//        assertTrue(
//            effects.contains(TaskListEffect.NavigateToTaskDetail(1))
//        )
//
//        job.cancel()
//    }
//
//    @Test
//    fun `OnAddTaskClick should emit NavigateToAddTask effect`() = runTest {
//        val effects = mutableListOf<TaskListEffect>()
//
//        val job = launch {
//            viewModel.effect.collect {
//                effects.add(it)
//            }
//        }
//
//        viewModel.onEvent(TaskListEvent.OnAddTaskClick)
//        advanceUntilIdle()
//
//        assertTrue(
//            effects.contains(TaskListEffect.NavigateToAddTask)
//        )
//
//        job.cancel()
//    }
//}