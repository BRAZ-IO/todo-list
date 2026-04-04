package com.example.todolist.controller;

import com.example.todolist.entity.Todo;
import com.example.todolist.service.TodoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TodoController.class)
class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private TodoService todoService;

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
    void getAllTodos_ShouldReturnListOfTodos() throws Exception {
        List<Todo> todos = Arrays.asList(testTodo);
        when(todoService.getAllTodos()).thenReturn(todos);

        mockMvc.perform(get("/api/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Todo"))
                .andExpect(jsonPath("$[0].description").value("Test Description"));

        verify(todoService, times(1)).getAllTodos();
    }

    @Test
    void getTodoById_WhenTodoExists_ShouldReturnTodo() throws Exception {
        when(todoService.getTodoById(1L)).thenReturn(Optional.of(testTodo));

        mockMvc.perform(get("/api/todos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Test Todo"))
                .andExpect(jsonPath("$.id").value(1));

        verify(todoService, times(1)).getTodoById(1L);
    }

    @Test
    void getTodoById_WhenTodoNotExists_ShouldReturn404() throws Exception {
        when(todoService.getTodoById(1L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/todos/1"))
                .andExpect(status().isNotFound());

        verify(todoService, times(1)).getTodoById(1L);
    }

    @Test
    void createTodo_WithValidData_ShouldReturn201() throws Exception {
        when(todoService.createTodo(any(Todo.class))).thenReturn(testTodo);

        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testTodo)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Test Todo"));

        verify(todoService, times(1)).createTodo(any(Todo.class));
    }

    @Test
    void createTodo_WithInvalidData_ShouldReturn400() throws Exception {
        testTodo.setTitle(null);
        when(todoService.createTodo(any(Todo.class))).thenThrow(new IllegalArgumentException("Title cannot be null"));

        mockMvc.perform(post("/api/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(testTodo)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateTodo_WhenTodoExists_ShouldReturn200() throws Exception {
        Todo updatedTodo = new Todo("Updated Title", "Updated Description");
        when(todoService.updateTodo(eq(1L), any(Todo.class))).thenReturn(testTodo);

        mockMvc.perform(put("/api/todos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedTodo)))
                .andExpect(status().isOk());

        verify(todoService, times(1)).updateTodo(eq(1L), any(Todo.class));
    }

    @Test
    void updateTodo_WhenTodoNotExists_ShouldReturn404() throws Exception {
        Todo updatedTodo = new Todo("Updated Title", "Updated Description");
        when(todoService.updateTodo(eq(1L), any(Todo.class))).thenThrow(new RuntimeException("Todo not found"));

        mockMvc.perform(put("/api/todos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedTodo)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteTodo_WhenTodoExists_ShouldReturn204() throws Exception {
        doNothing().when(todoService).deleteTodo(1L);

        mockMvc.perform(delete("/api/todos/1"))
                .andExpect(status().isNoContent());

        verify(todoService, times(1)).deleteTodo(1L);
    }

    @Test
    void deleteTodo_WhenTodoNotExists_ShouldReturn404() throws Exception {
        doThrow(new RuntimeException("Todo not found")).when(todoService).deleteTodo(1L);

        mockMvc.perform(delete("/api/todos/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getTodosByStatus_ShouldReturnFilteredTodos() throws Exception {
        List<Todo> todos = Arrays.asList(testTodo);
        when(todoService.getTodosByStatus(false)).thenReturn(todos);

        mockMvc.perform(get("/api/todos/status/false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].completed").value(false));

        verify(todoService, times(1)).getTodosByStatus(false);
    }

    @Test
    void searchTodos_ShouldReturnMatchingTodos() throws Exception {
        List<Todo> todos = Arrays.asList(testTodo);
        when(todoService.searchTodosByTitle("Test")).thenReturn(todos);

        mockMvc.perform(get("/api/todos/search")
                        .param("title", "Test"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Test Todo"));

        verify(todoService, times(1)).searchTodosByTitle("Test");
    }

    @Test
    void markAsCompleted_WhenTodoExists_ShouldReturn200() throws Exception {
        when(todoService.markAsCompleted(1L)).thenReturn(testTodo);

        mockMvc.perform(patch("/api/todos/1/complete"))
                .andExpect(status().isOk());

        verify(todoService, times(1)).markAsCompleted(1L);
    }

    @Test
    void markAsCompleted_WhenTodoNotExists_ShouldReturn404() throws Exception {
        when(todoService.markAsCompleted(1L)).thenThrow(new RuntimeException("Todo not found"));

        mockMvc.perform(patch("/api/todos/1/complete"))
                .andExpect(status().isNotFound());
    }

    @Test
    void markAsPending_WhenTodoExists_ShouldReturn200() throws Exception {
        when(todoService.markAsPending(1L)).thenReturn(testTodo);

        mockMvc.perform(patch("/api/todos/1/pending"))
                .andExpect(status().isOk());

        verify(todoService, times(1)).markAsPending(1L);
    }

    @Test
    void getPendingTodosCount_ShouldReturnCount() throws Exception {
        when(todoService.getPendingTodosCount()).thenReturn(5L);

        mockMvc.perform(get("/api/todos/stats/pending"))
                .andExpect(status().isOk())
                .andExpect(content().string("5"));

        verify(todoService, times(1)).getPendingTodosCount();
    }

    @Test
    void getCompletedTodosCount_ShouldReturnCount() throws Exception {
        when(todoService.getCompletedTodosCount()).thenReturn(3L);

        mockMvc.perform(get("/api/todos/stats/completed"))
                .andExpect(status().isOk())
                .andExpect(content().string("3"));

        verify(todoService, times(1)).getCompletedTodosCount();
    }
}
