package main

class TaskController (
    private val taskManager: TaskManager,
){
    fun handle(command: Command):Result{
        return when(command){
            is Command.AddTask -> {
                taskManager.addTask(command.title)
                Result.Success
            }
            is Command.StartTask -> {
                if (taskManager.start(command.index)) Result.Success
                else Result.Error("Cannot start a new task.")
            }
            is Command.CompleteTask -> {
                if (taskManager.complete(command.index)) Result.Success
                else Result.Error("Cannot complete task.")
            }
            is Command.RemoveTask -> {
                if (taskManager.removeTask(command.index)) Result.Success
                else Result.Error("Cannot remove task.")
            }
            is Command.ShowAll -> {
                Result.TaskList(taskManager.getAllTasks())
            }
            is Command.ShowCompleted -> {
                Result.TaskList(taskManager.getCompletedTasks())
            }
        }
    }
}