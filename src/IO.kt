package main

import kotlin.system.exitProcess

class IO() {
    fun screen(tasks: TaskManager){
        val controller =  TaskController(tasks)
        var result: Result
        lateinit var command: Command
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
                        "1" -> command = Command.StartTask(tNum)
                        "2" -> command = Command.CompleteTask(tNum)
                        "3" -> command = Command.RemoveTask(tNum)
                        else -> continue
                    }
                }
                "5" -> exitProcess(0)
                else -> continue
                }
                result = controller.handle(command)
                when(result){
                    is Result.Success -> println("Success!")
                    is Result.Error -> println(result.message)
                    is Result.TaskList-> if(command is Command.ShowAll) showAll(result) else showCompleted(result)
                }
        }
    }
    fun showAll(taskHolder: Result.TaskList){
        if (taskHolder.tasks.isEmpty()) {
            println("YOU HAVE NO TASKS YET\n")
        } else {
            taskHolder.tasks.forEachIndexed { index, task ->
                println("${index+1}. ${task.title} | ${task.status}")
            }
            println()}
    }

    fun showCompleted(taskHolder: Result.TaskList){
        if (taskHolder.tasks.isEmpty()) {
            println("YOU HAVE NO COMPLETED TASKS YET\n")
        }else{
            taskHolder.tasks.forEachIndexed { index, task ->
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