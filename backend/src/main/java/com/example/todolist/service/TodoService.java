package com.example.todolist.service;

import com.example.todolist.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TodoService {

    Page<Todo> getAllTodos(Pageable pageable);
    List<Todo> getAllTodos();
    
    Page<Todo> getTodosByStatus(Boolean completed, Pageable pageable);
    List<Todo> getTodosByStatus(Boolean completed);
    
    Page<Todo> searchTodosByTitle(String title, Pageable pageable);
    List<Todo> searchTodosByTitle(String title);

    Optional<Todo> getTodoById(Long id);
    Todo createTodo(Todo todo);
    Todo updateTodo(Long id, Todo todo);
    void deleteTodo(Long id);
    Todo markAsCompleted(Long id);
    Todo markAsPending(Long id);

    long getPendingTodosCount();
    long getCompletedTodosCount();
}