package main

sealed class Command {
    data class AddTask(val title: String) : Command()
    data class StartTask(val index: Int) : Command()
    data class CompleteTask(val index: Int) : Command()
    data class RemoveTask(val index: Int) : Command()
    object ShowAll : Command()
    object ShowCompleted : Command()
}