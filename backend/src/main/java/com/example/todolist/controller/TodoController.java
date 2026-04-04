package com.example.todolist.controller;

import com.example.todolist.entity.Todo;
import com.example.todolist.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/todos")
public class TodoController {

    @Autowired
    private TodoService todoService;

    // Atualizado para paginação
    @GetMapping
    public ResponseEntity<Page<Todo>> getAllTodos(Pageable pageable) {
        Page<Todo> todos = todoService.getAllTodos(pageable);
        return ResponseEntity.ok(todos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Todo> getTodoById(@PathVariable Long id) {
        Optional<Todo> todo = todoService.getTodoById(id);
        return todo.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Todo> createTodo(@RequestBody Todo todo) {
        try {
            Todo createdTodo = todoService.createTodo(todo);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Todo> updateTodo(@PathVariable Long id, @RequestBody Todo todo) {
        try {
            Todo updatedTodo = todoService.updateTodo(id, todo);
            return ResponseEntity.ok(updatedTodo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        try {
            todoService.deleteTodo(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{completed}")
    public ResponseEntity<Page<Todo>> getTodosByStatus(@PathVariable Boolean completed, Pageable pageable) {
        Page<Todo> todos = todoService.getTodosByStatus(completed, pageable);
        return ResponseEntity.ok(todos);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Todo>> searchTodos(@RequestParam String title, Pageable pageable) {
        Page<Todo> todos = todoService.searchTodosByTitle(title, pageable);
        return ResponseEntity.ok(todos);
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Todo> markAsCompleted(@PathVariable Long id) {
        try {
            Todo todo = todoService.markAsCompleted(id);
            return ResponseEntity.ok(todo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/pending")
    public ResponseEntity<Todo> markAsPending(@PathVariable Long id) {
        try {
            Todo todo = todoService.markAsPending(id);
            return ResponseEntity.ok(todo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats/pending")
    public ResponseEntity<Long> getPendingTodosCount() {
        long count = todoService.getPendingTodosCount();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/stats/completed")
    public ResponseEntity<Long> getCompletedTodosCount() {
        long count = todoService.getCompletedTodosCount();
        return ResponseEntity.ok(count);
    }
}