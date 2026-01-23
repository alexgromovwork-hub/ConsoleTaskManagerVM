package main

import kotlin.system.exitProcess

class IO() {
    fun screen(tasks: TaskManager){
        val controller =  TaskController(tasks)
        var result: Result
        var command: Command
        while(true){
            println("1. Show all your tasks \n2. Show your completed tasks \n3. Add new task \n4. Select task to delete or change status\n5. Exit app")
            val answer = readln()
            when(answer){
                "1" -> command = Command.ShowAll
                "2" -> command = Command.ShowCompleted
                "3" -> command = Command.AddTask(addTask())
                "4" -> {
                    println("Select task")
                    val taskNum = readln()
                    if (!inputIntCheck(taskNum)){
                        println("Wrong input. You need to enter a number of task\n")
                        continue
                    }
                    val tNum = taskNum.toInt()-1
//                    if(!tasks.rangeCheck(tNum)){
//                        println("There is no such task")
//                        continue
//                    }
//                    println("You've chosen task: ${tasks.getAllTasks()[tNum].title}")
                    println("Select action:\n1. Change task status to \"IN PROGRESS\"\n2. Change task status to \"DONE\"\n3. Delete task")
                    when (readln()){
                        "1" -> if(!tasks.start(tNum)) println("Unable to start the task. There's no such task or it's already completed\n")
                        "2" -> if(!tasks.complete(tNum)) println("Unable to complete the task. There's no such task or it's already completed\n")
                        "3" -> if(!tasks.removeTask(tNum)) println("Unable to remove the task. There's no such task\n")
                        else -> continue
                    }
                }
                "5" -> exitProcess(0)
                else -> continue
            }
        }
    }
    fun showAll(tasks: Result.TaskList){
        if (tasks.tasks.isEmpty()) {
            println("YOU HAVE NO TASKS YET\n")
        } else {
            tasks.tasks.forEachIndexed { index, task ->
                println("${index+1}. ${task.title} | ${task.status}")
            }
            println()}
    }

    fun showCompleted(tasks: TaskManager){
        if (tasks.getAllTasks().isEmpty()) {
            println("YOU HAVE NO TASKS YET\n")
        }else{
            tasks.getCompletedTasks().forEachIndexed { index, task ->
                println("${index+1}. ${task.title}")
            }
            println()}
    }
    fun addTask(): String{
        println("Enter your task:")
        return readln()
    }
    fun inputIntCheck(input: String): Boolean{
        return input.toIntOrNull() != null
    }
}