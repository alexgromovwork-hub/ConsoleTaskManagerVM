package main

sealed class Result {
    object Success : Result()
    data class Error(val message: String) : Result()
    data class TaskList(val tasks: List<Task>) : Result()
}