package com.example.todolist.service;

import com.example.todolist.entity.Todo;
import com.example.todolist.exception.TodoNotFoundException;
import com.example.todolist.exception.InvalidTodoException;
import com.example.todolist.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoServiceImpl implements TodoService {

    @Autowired
    private TodoRepository todoRepository;

    @Override
    public Page<Todo> getAllTodos(Pageable pageable) {
        return todoRepository.findAll(pageable);
    }

    @Override
    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    @Override
    public Page<Todo> getTodosByStatus(Boolean completed, Pageable pageable) {
        return todoRepository.findByCompleted(completed, pageable);
    }

    @Override
    public List<Todo> getTodosByStatus(Boolean completed) {
        return todoRepository.findByCompleted(completed);
    }

    @Override
    public Page<Todo> searchTodosByTitle(String title, Pageable pageable) {
        return todoRepository.findByTitleContainingIgnoreCase(title, pageable);
    }

    @Override
    public List<Todo> searchTodosByTitle(String title) {
        return todoRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public Optional<Todo> getTodoById(Long id) {
        return todoRepository.findById(id);
    }

    @Override
    public Todo createTodo(Todo todo) {
        if (todo.getTitle() == null || todo.getTitle().trim().isEmpty()) {
            throw new InvalidTodoException("Title cannot be null or empty");
        }
        todo.setCompleted(false);
        return todoRepository.save(todo);
    }

    @Override
    public Todo updateTodo(Long id, Todo todo) {
        Optional<Todo> existingTodo = todoRepository.findById(id);
        if (existingTodo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }

        Todo todoToUpdate = existingTodo.get();
        if (todo.getTitle() != null && !todo.getTitle().trim().isEmpty()) {
            todoToUpdate.setTitle(todo.getTitle());
        }
        if (todo.getDescription() != null) {
            todoToUpdate.setDescription(todo.getDescription());
        }
        if (todo.getCompleted() != null) {
            todoToUpdate.setCompleted(todo.getCompleted());
        }

        return todoRepository.save(todoToUpdate);
    }

    @Override
    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }

    @Override
    public Todo markAsCompleted(Long id) {
        Optional<Todo> todo = todoRepository.findById(id);
        if (todo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }

        Todo todoToUpdate = todo.get();
        todoToUpdate.setCompleted(true);
        return todoRepository.save(todoToUpdate);
    }

    @Override
    public Todo markAsPending(Long id) {
        Optional<Todo> todo = todoRepository.findById(id);
        if (todo.isEmpty()) {
            throw new TodoNotFoundException("Todo not found with id: " + id);
        }

        Todo todoToUpdate = todo.get();
        todoToUpdate.setCompleted(false);
        return todoRepository.save(todoToUpdate);
    }

    @Override
    public long getPendingTodosCount() {
        return todoRepository.countByCompletedFalse();
    }

    @Override
    public long getCompletedTodosCount() {
        return todoRepository.countByCompletedTrue();
    }
}