
/* A simple command-line task manager application in Kotlin
    This application allows users to add, view, complete, and delete tasks.
    The tasks are stored in memory using a mutable list.
    Each task has a unique ID, a title, and a completion status.
    The application is designed to be simple and easy to use, making it a great starting point for anyone looking to learn Kotlin or build a basic command-line application.
*/


/* Task data class 
First, I define a Task data class.
A data class in Kotlin is used to represent simple data objects.
This class defines three properties:*/

data class Task(
    val id: Int,
    var title: String,
    var completed: Boolean = false
)


/* Global variables for task storage 
Next, I store tasks using a Kotlin collection.
The mutableListOf function creates a dynamic list that can grow as tasks are added.
Each time a new task is created, the taskIdCounter increases so that every task receives a unique ID.*/

val tasks = mutableListOf<Task>()
var taskIdCounter = 1


/* The main Function 
Main Function and Menu
The program starts in the main function.
The while(true) loop keeps the application running continuously until the user chooses to exit.
Inside the loop, the program prints the menu and asks the user to choose an option.
The program uses a when expression, which works similarly to a switch statement in other languages.
Each option calls a specific function responsible for performing that task.*/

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


/* function to add tasks 
The addTask() function collects user input and creates a new task.
The readLine() function allows the user to type input into the console.
Next, a new Task object is created and added to the list.*/

fun addTask() {

    print("Enter task title: ")
    val title = readLine() ?: ""

    val task = Task(taskIdCounter++, title)

    tasks.add(task)

    println("Task added successfully!")
}

/* function to view tasks 
The viewTasks() function displays all tasks stored in the list.
A loop goes through each task and prints its details.
The program also determines whether the task is completed and prints the correct symbol*/

fun viewTasks() {

    if (tasks.isEmpty()) {
        println("No tasks available.")
        return
    }

    println("\nCurrent Tasks:")
    for (task in tasks) {
        val status = if (task.completed) "Completed ✅" else "Pending ❌"
        println("ID: ${task.id}, Title: ${task.title}, Status: $status")
    }
}



/* function to complete tasks 
Completing Tasks
The completeTask() function allows the user to mark a task as finished.
The program asks the user for a task ID and then searches the list for that task.
If the task exists, its completed property is updated to true.*/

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

/* function to delete tasks 
The deleteTask() function removes a task from the list.
It uses the Kotlin function removeIf to delete the task with the matching ID.
This updates the list immediately.*/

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

/*In conclusion, this project will helpe to understand several important Kotlin concepts, including:
data classes
collections
loops
functions
user input handling
The application is designed to be simple and easy to use, 
making it a great starting point for anyone looking to learn Kotlin or build a basic command-line application.
 */