# Todo List in Java

A simple todo list implemented in Java using `ArrayList`.

## Features

- ✅ Add new tasks
- 🗑️ Remove existing tasks
- 📋 Display all tasks
- 🚪 Exit the program

## How to Run

1. Compile the file:
   ```bash
   javac TodoList.java
   ```

2. Run the program:
   ```bash
   java TodoList
   ```

## How to Use

The program displays a menu with 4 options:

1. **Add** - Type a new task to add to the list
2. **Remove** - Choose the task number you want to remove
3. **Show** - Displays all registered tasks
4. **Exit** - Closes the program

## Code Structure

- `ArrayList<String> todos` - Stores the tasks
- `addTodo(String item)` - Adds a task
- `removeTodo(int index)` - Removes a task by index
- `displayTodos()` - Shows all tasks

## Requirements

- Java JDK 8 or higher
- Terminal/command line for execution
