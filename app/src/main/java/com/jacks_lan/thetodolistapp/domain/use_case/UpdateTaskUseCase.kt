package com.jacks_lan.thetodolistapp.domain.use_case

import com.jacks_lan.thetodolistapp.domain.repository.TaskRepository
import com.jacks_lan.thetodolistapp.domain.model.TaskItem
import com.jacks_lan.thetodolistapp.domain.model.toTaskItemEntity
import javax.inject.Inject

class UpdateTaskUseCase  @Inject constructor(
    val taskRepository: TaskRepository
) {
    suspend operator fun invoke( taskItem: TaskItem) {
        taskRepository.updateTask(taskItem.toTaskItemEntity())
    }
}