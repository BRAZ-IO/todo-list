package com.example.todolist.repository;

import com.example.todolist.entity.Todo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Paginação por status
    Page<Todo> findByCompleted(Boolean completed, Pageable pageable);

    // Paginação por título
    Page<Todo> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // Contadores
    long countByCompletedFalse();
    long countByCompletedTrue();
}