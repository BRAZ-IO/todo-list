package com.example.todolist.service;

import com.example.todolist.entity.Todo;
import java.util.List;
import java.util.Optional;

public interface TodoService {
    
    List<Todo> getAllTodos();
    
    Optional<Todo> getTodoById(Long id);
    
    Todo createTodo(Todo todo);
    
    Todo updateTodo(Long id, Todo todo);
    
    void deleteTodo(Long id);
    
    List<Todo> getTodosByStatus(Boolean completed);
    
    List<Todo> searchTodosByTitle(String title);
    
    Todo markAsCompleted(Long id);
    
    Todo markAsPending(Long id);
    
    long getPendingTodosCount();
    
    long getCompletedTodosCount();
}
