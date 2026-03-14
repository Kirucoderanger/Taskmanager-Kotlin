/* A simple command-line task manager application in Kotlin */
/* This application allows users to add, view, complete, and delete tasks. */
/* The tasks are stored in memory using a mutable list. */
/* Each task has a unique ID, a title, and a completion status. */
""" A simple command-line task manager application in Kotlin
    This application allows users to add, view, complete, and delete tasks.
    The tasks are stored in memory using a mutable list.
    Each task has a unique ID, a title, and a completion status.
"""


/* Task data class */

data class Task(
    val id: Int,
    var title: String,
    var completed: Boolean = false
)


/* Global variables for task storage */
val tasks = mutableListOf<Task>()
var taskIdCounter = 1


/* The main Function */
fun main() {

    while (true) {

        println("\n===== Task Manager =====")
        println("1. Add Task")
        println("2. View Tasks")
        println("3. Complete Task")
        println("4. Delete Task")
        println("5. Exit")

        print("Choose an option: ")
        val choice = readLine()

        when (choice) {
            "1" -> addTask()
            "2" -> viewTasks()
            "3" -> completeTask()
            "4" -> deleteTask()
            "5" -> {
                println("Goodbye!")
                return
            }
            else -> println("Invalid option")
        }
    }
}


/* function to add tasks */

fun addTask() {

    print("Enter task title: ")
    val title = readLine() ?: ""

    val task = Task(taskIdCounter++, title)

    tasks.add(task)

    println("Task added successfully!")
}

/* function to view tasks */
fun viewTasks() {

    if (tasks.isEmpty()) {
        println("No tasks available.")
        return
    }

    println("\nYour Tasks:")

    for (task in tasks) {

        val status = if (task.completed) "✓" else "✗"

        println("${task.id}. ${task.title} [$status]")
    }
}

/* function to complete tasks */
fun completeTask() {

    print("Enter task ID to complete: ")
    val id = readLine()?.toIntOrNull()

    val task = tasks.find { it.id == id }

    if (task != null) {
        task.completed = true
        println("Task marked as completed.")
    } else {
        println("Task not found.")
    }
}

/* function to delete tasks */

fun deleteTask() {

    print("Enter task ID to delete: ")
    val id = readLine()?.toIntOrNull()

    val task = tasks.find { it.id == id }

    if (task != null) {
        tasks.remove(task)
        println("Task deleted successfully.")
    } else {
        println("Task not found.")
    }
}

/* TaskManager class to manage tasks */
/* 
class TaskManager {
    private val tasks = mutableListOf<Task>()
    private var nextId = 1

    fun addTask(title: String) {
        val task = Task(id = nextId++, title = title)
        tasks.add(task)
        println("Added task: $task")
    }

    fun completeTask(id: Int) {
        val task = tasks.find { it.id == id }
        if (task != null) {
            task.completed = true
            println("Completed task: $task")
        } else {
            println("Task with id $id not found.")
        }
    }

    fun listTasks() {
        println("Tasks:")
        tasks.forEach { println(it) }
    }
}
*/

/* Main function to demonstrate TaskManager usage */
/*
fun main() {
    val taskManager = TaskManager()

    taskManager.addTask("Buy groceries")
    taskManager.addTask("Clean the house")
    taskManager.addTask("Finish homework")

    taskManager.listTasks()

    taskManager.completeTask(2)

    taskManager.listTasks()
}
    */


