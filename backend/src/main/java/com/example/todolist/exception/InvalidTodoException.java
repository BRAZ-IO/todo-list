package com.example.todolist.exception;

public class InvalidTodoException extends RuntimeException {
    
    public InvalidTodoException(String message) {
        super(message);
    }
}
