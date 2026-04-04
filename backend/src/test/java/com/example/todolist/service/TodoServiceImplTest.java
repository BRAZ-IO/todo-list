package com.example.todolist.service;

import com.example.todolist.entity.Todo;
import com.example.todolist.exception.TodoNotFoundException;
import com.example.todolist.exception.InvalidTodoException;
import com.example.todolist.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceImplTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoServiceImpl todoService;

    private Todo testTodo;

    @BeforeEach
    void setUp() {
        testTodo = new Todo("Test Todo", "Test Description");
        testTodo.setId(1L);
        testTodo.setCompleted(false);
        testTodo.setCreatedAt(LocalDateTime.now());
        testTodo.setUpdatedAt(LocalDateTime.now());
    }

    @Test
    void getAllTodos_ShouldReturnAllTodos() {
        when(todoRepository.findAll()).thenReturn(Arrays.asList(testTodo));

        List<Todo> todos = todoService.getAllTodos();

        assertNotNull(todos);
        assertEquals(1, todos.size());
        assertEquals("Test Todo", todos.get(0).getTitle());
        verify(todoRepository, times(1)).findAll();
    }

    @Test
    void getTodoById_WhenTodoExists_ShouldReturnTodo() {
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));

        Optional<Todo> result = todoService.getTodoById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Todo", result.get().getTitle());
        verify(todoRepository, times(1)).findById(1L);
    }

    @Test
    void getTodoById_WhenTodoNotExists_ShouldReturnEmpty() {
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        Optional<Todo> result = todoService.getTodoById(1L);

        assertFalse(result.isPresent());
        verify(todoRepository, times(1)).findById(1L);
    }

    @Test
    void createTodo_WithValidData_ShouldReturnCreatedTodo() {
        when(todoRepository.save(any(Todo.class))).thenReturn(testTodo);

        Todo result = todoService.createTodo(testTodo);

        assertNotNull(result);
        assertEquals("Test Todo", result.getTitle());
        assertFalse(result.getCompleted());
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    void createTodo_WithNullTitle_ShouldThrowException() {
        testTodo.setTitle(null);

        assertThrows(InvalidTodoException.class, () -> todoService.createTodo(testTodo));
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void createTodo_WithEmptyTitle_ShouldThrowException() {
        testTodo.setTitle("");

        assertThrows(InvalidTodoException.class, () -> todoService.createTodo(testTodo));
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void updateTodo_WhenTodoExists_ShouldReturnUpdatedTodo() {
        Todo updatedTodo = new Todo("Updated Title", "Updated Description");
        updatedTodo.setCompleted(true);

        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        when(todoRepository.save(any(Todo.class))).thenReturn(testTodo);

        Todo result = todoService.updateTodo(1L, updatedTodo);

        assertNotNull(result);
        verify(todoRepository, times(1)).findById(1L);
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    void updateTodo_WhenTodoNotExists_ShouldThrowException() {
        Todo updatedTodo = new Todo("Updated Title", "Updated Description");

        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(TodoNotFoundException.class, () -> todoService.updateTodo(1L, updatedTodo));
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void deleteTodo_WhenTodoExists_ShouldDeleteTodo() {
        when(todoRepository.existsById(1L)).thenReturn(true);
        doNothing().when(todoRepository).deleteById(1L);

        todoService.deleteTodo(1L);

        verify(todoRepository, times(1)).existsById(1L);
        verify(todoRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteTodo_WhenTodoNotExists_ShouldThrowException() {
        when(todoRepository.existsById(1L)).thenReturn(false);

        assertThrows(TodoNotFoundException.class, () -> todoService.deleteTodo(1L));
        verify(todoRepository, never()).deleteById(1L);
    }

    @Test
    void getTodosByStatus_ShouldReturnFilteredTodos() {
        when(todoRepository.findByCompleted(false)).thenReturn(Arrays.asList(testTodo));

        List<Todo> todos = todoService.getTodosByStatus(false);

        assertNotNull(todos);
        assertEquals(1, todos.size());
        verify(todoRepository, times(1)).findByCompleted(false);
    }

    @Test
    void searchTodosByTitle_ShouldReturnMatchingTodos() {
        when(todoRepository.findByTitleContainingIgnoreCase("Test")).thenReturn(Arrays.asList(testTodo));

        List<Todo> todos = todoService.searchTodosByTitle("Test");

        assertNotNull(todos);
        assertEquals(1, todos.size());
        verify(todoRepository, times(1)).findByTitleContainingIgnoreCase("Test");
    }

    @Test
    void markAsCompleted_WhenTodoExists_ShouldMarkAsCompleted() {
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        when(todoRepository.save(any(Todo.class))).thenReturn(testTodo);

        Todo result = todoService.markAsCompleted(1L);

        assertNotNull(result);
        assertTrue(result.getCompleted());
        verify(todoRepository, times(1)).findById(1L);
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    void markAsCompleted_WhenTodoNotExists_ShouldThrowException() {
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(TodoNotFoundException.class, () -> todoService.markAsCompleted(1L));
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void markAsPending_WhenTodoExists_ShouldMarkAsPending() {
        testTodo.setCompleted(true);
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        when(todoRepository.save(any(Todo.class))).thenReturn(testTodo);

        Todo result = todoService.markAsPending(1L);

        assertNotNull(result);
        assertFalse(result.getCompleted());
        verify(todoRepository, times(1)).findById(1L);
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    void markAsPending_WhenTodoNotExists_ShouldThrowException() {
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(TodoNotFoundException.class, () -> todoService.markAsPending(1L));
        verify(todoRepository, never()).save(any(Todo.class));
    }

    @Test
    void getPendingTodosCount_ShouldReturnCount() {
        when(todoRepository.countPendingTodos()).thenReturn(5L);

        long count = todoService.getPendingTodosCount();

        assertEquals(5L, count);
        verify(todoRepository, times(1)).countPendingTodos();
    }

    @Test
    void getCompletedTodosCount_ShouldReturnCount() {
        when(todoRepository.countCompletedTodos()).thenReturn(3L);

        long count = todoService.getCompletedTodosCount();

        assertEquals(3L, count);
        verify(todoRepository, times(1)).countCompletedTodos();
    }
}
