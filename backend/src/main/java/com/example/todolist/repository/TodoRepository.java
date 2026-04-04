package com.example.todolist.repository;

import com.example.todolist.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    
    List<Todo> findByCompleted(Boolean completed);
    
    List<Todo> findByTitleContainingIgnoreCase(String title);
    
    @Query("SELECT t FROM Todo t WHERE t.completed = :completed AND t.title LIKE %:title%")
    List<Todo> findByCompletedAndTitleContaining(@Param("completed") Boolean completed, @Param("title") String title);
    
    @Query("SELECT COUNT(t) FROM Todo t WHERE t.completed = false")
    long countPendingTodos();
    
    @Query("SELECT COUNT(t) FROM Todo t WHERE t.completed = true")
    long countCompletedTodos();
}
