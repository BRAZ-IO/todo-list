package com.example.todolist.repository;

import com.example.todolist.entity.Todo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class TodoRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private TodoRepository todoRepository;

    private Todo testTodo;

    @BeforeEach
    void setUp() {
        testTodo = new Todo("Test Todo", "Test Description");
        testTodo.setCompleted(false);
    }

    @Test
    void saveTodo_ShouldPersistTodo() {
        Todo savedTodo = todoRepository.save(testTodo);

        assertNotNull(savedTodo);
        assertNotNull(savedTodo.getId());
        assertEquals("Test Todo", savedTodo.getTitle());
        assertEquals("Test Description", savedTodo.getDescription());
        assertFalse(savedTodo.getCompleted());
    }

    @Test
    void findById_WhenTodoExists_ShouldReturnTodo() {
        Todo savedTodo = entityManager.persist(testTodo);

        Todo foundTodo = todoRepository.findById(savedTodo.getId()).orElse(null);

        assertNotNull(foundTodo);
        assertEquals(savedTodo.getId(), foundTodo.getId());
        assertEquals("Test Todo", foundTodo.getTitle());
    }

    @Test
    void findAll_ShouldReturnAllTodos() {
        Todo todo1 = new Todo("Todo 1", "Description 1");
        Todo todo2 = new Todo("Todo 2", "Description 2");
        
        entityManager.persist(todo1);
        entityManager.persist(todo2);

        List<Todo> todos = todoRepository.findAll();

        assertEquals(2, todos.size());
    }

    @Test
    void deleteById_ShouldDeleteTodo() {
        Todo savedTodo = entityManager.persist(testTodo);
        
        todoRepository.deleteById(savedTodo.getId());
        
        Todo deletedTodo = todoRepository.findById(savedTodo.getId()).orElse(null);
        assertNull(deletedTodo);
    }

    @Test
    void findByCompleted_WhenCompletedFalse_ShouldReturnPendingTodos() {
        Todo todo1 = new Todo("Pending Todo", "Description");
        todo1.setCompleted(false);
        
        Todo todo2 = new Todo("Completed Todo", "Description");
        todo2.setCompleted(true);
        
        entityManager.persist(todo1);
        entityManager.persist(todo2);

        List<Todo> pendingTodos = todoRepository.findByCompleted(false);

        assertEquals(1, pendingTodos.size());
        assertFalse(pendingTodos.get(0).getCompleted());
    }

    @Test
    void findByCompleted_WhenCompletedTrue_ShouldReturnCompletedTodos() {
        Todo todo1 = new Todo("Pending Todo", "Description");
        todo1.setCompleted(false);
        
        Todo todo2 = new Todo("Completed Todo", "Description");
        todo2.setCompleted(true);
        
        entityManager.persist(todo1);
        entityManager.persist(todo2);

        List<Todo> completedTodos = todoRepository.findByCompleted(true);

        assertEquals(1, completedTodos.size());
        assertTrue(completedTodos.get(0).getCompleted());
    }

    @Test
    void findByTitleContainingIgnoreCase_ShouldReturnMatchingTodos() {
        Todo todo1 = new Todo("Buy Groceries", "Description");
        Todo todo2 = new Todo("Buy Books", "Description");
        Todo todo3 = new Todo("Clean House", "Description");
        
        entityManager.persist(todo1);
        entityManager.persist(todo2);
        entityManager.persist(todo3);

        List<Todo> todos = todoRepository.findByTitleContainingIgnoreCase("buy");

        assertEquals(2, todos.size());
    }

    @Test
    void findByTitleContainingIgnoreCase_CaseInsensitive_ShouldReturnMatchingTodos() {
        Todo todo1 = new Todo("Buy Groceries", "Description");
        
        entityManager.persist(todo1);

        List<Todo> todos1 = todoRepository.findByTitleContainingIgnoreCase("buy");
        List<Todo> todos2 = todoRepository.findByTitleContainingIgnoreCase("BUY");
        List<Todo> todos3 = todoRepository.findByTitleContainingIgnoreCase("Buy");

        assertEquals(1, todos1.size());
        assertEquals(1, todos2.size());
        assertEquals(1, todos3.size());
    }

    @Test
    void countPendingTodos_ShouldReturnCorrectCount() {
        Todo todo1 = new Todo("Pending 1", "Description");
        todo1.setCompleted(false);
        
        Todo todo2 = new Todo("Pending 2", "Description");
        todo2.setCompleted(false);
        
        Todo todo3 = new Todo("Completed", "Description");
        todo3.setCompleted(true);
        
        entityManager.persist(todo1);
        entityManager.persist(todo2);
        entityManager.persist(todo3);

        long count = todoRepository.countPendingTodos();

        assertEquals(2, count);
    }

    @Test
    void countCompletedTodos_ShouldReturnCorrectCount() {
        Todo todo1 = new Todo("Completed 1", "Description");
        todo1.setCompleted(true);
        
        Todo todo2 = new Todo("Completed 2", "Description");
        todo2.setCompleted(true);
        
        Todo todo3 = new Todo("Pending", "Description");
        todo3.setCompleted(false);
        
        entityManager.persist(todo1);
        entityManager.persist(todo2);
        entityManager.persist(todo3);

        long count = todoRepository.countCompletedTodos();

        assertEquals(2, count);
    }

    @Test
    void existsById_WhenTodoExists_ShouldReturnTrue() {
        Todo savedTodo = entityManager.persist(testTodo);

        assertTrue(todoRepository.existsById(savedTodo.getId()));
    }

    @Test
    void existsById_WhenTodoNotExists_ShouldReturnFalse() {
        assertFalse(todoRepository.existsById(999L));
    }
}
