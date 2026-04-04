# Todo-List Backend

This is the backend for the **Todo-List application**, written in **Java**.  
It lets you manage tasks (todos) and is designed to be easy to extend into a full REST API later.


## What it does

- Add tasks  
- Remove tasks  
- View all tasks  
- Simple command-line interface  
- Ready for future REST API integration  


## Getting Started

### Prerequisites

- Java JDK 8 or higher  

### Clone and run

```bash
git clone https://github.com/BRAZ-IO/todo-list.git
cd todo-list
javac -d bin src/backend/*.java
java -cp bin Main
````

Follow the menu in the terminal:

1. Add Task
2. Remove Task
3. Show All Tasks
4. Exit

---

## Future API (planned)

If we turn this into a REST API, it could have endpoints like:

| Method | Endpoint    | Description    |
| ------ | ----------- | -------------- |
| GET    | /tasks      | List all tasks |
| POST   | /tasks      | Add a new task |
| PUT    | /tasks/{id} | Update a task  |
| DELETE | /tasks/{id} | Remove a task  |

Example request to add a task:

```json
{
  "title": "Buy groceries",
  "description": "Milk, eggs, bread"
}
```

Example response:

```json
{
  "id": 1,
  "title": "Buy groceries",
  "description": "Milk, eggs, bread",
  "status": "pending"
}
```

---

## Improvements we want to do

* Make it a real REST API with Spring Boot
* Add Swagger/OpenAPI docs
* Store tasks in a real database (PostgreSQL)
* Add authentication (JWT)
* Pagination for large lists
* Docker support
* Logging and audit trails
* CI/CD pipeline


## Contributing

* Fork the repo
* Create a new branch
* Make your changes
* Commit and push
* Open a Pull Request


## License

MIT License.


