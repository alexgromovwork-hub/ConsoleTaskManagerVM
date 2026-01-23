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
                else Result.Error("Unable to start the task. There's no such task or it's already completed\n")
            }
            is Command.CompleteTask -> {
                if (taskManager.complete(command.index)) Result.Success
                else Result.Error("Unable to complete the task. There's no such task or it's already completed\n")
            }
            is Command.RemoveTask -> {
                if (taskManager.removeTask(command.index)) Result.Success
                else Result.Error("Unable to remove the task. There's no such task\n")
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