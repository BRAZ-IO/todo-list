package com.example.todolist.repository;

import com.example.todolist.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Paginação por status
    Page<Todo> findByCompleted(Boolean completed, Pageable pageable);
    List<Todo> findByCompleted(Boolean completed);

    // Paginação por título
    Page<Todo> findByTitleContainingIgnoreCase(String title, Pageable pageable);
    List<Todo> findByTitleContainingIgnoreCase(String title);

    // Contadores
    long countByCompletedFalse();
    long countByCompletedTrue();
    
    // Métodos legados para compatibilidade com testes
    default long countPendingTodos() {
        return countByCompletedFalse();
    }
    
    default long countCompletedTodos() {
        return countByCompletedTrue();
    }
}