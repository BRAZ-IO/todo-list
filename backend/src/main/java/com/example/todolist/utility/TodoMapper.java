package com.example.todolist.utility;

import com.example.todolist.dto.TodoDto;
import com.example.todolist.dto.CreateTodoRequest;
import com.example.todolist.dto.UpdateTodoRequest;
import com.example.todolist.entity.Todo;
import org.springframework.stereotype.Component;

@Component
public class TodoMapper {
    
    public TodoDto toDto(Todo todo) {
        if (todo == null) {
            return null;
        }
        
        return new TodoDto(
            todo.getId(),
            todo.getTitle(),
            todo.getDescription(),
            todo.getCompleted(),
            todo.getCreatedAt(),
            todo.getUpdatedAt()
        );
    }
    
    public Todo toEntity(CreateTodoRequest request) {
        if (request == null) {
            return null;
        }
        
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setDescription(request.getDescription());
        todo.setCompleted(false);
        
        return todo;
    }
    
    public void updateEntityFromRequest(UpdateTodoRequest request, Todo todo) {
        if (request == null || todo == null) {
            return;
        }
        
        if (request.getTitle() != null) {
            todo.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) {
            todo.setDescription(request.getDescription());
        }
        if (request.getCompleted() != null) {
            todo.setCompleted(request.getCompleted());
        }
    }
}
