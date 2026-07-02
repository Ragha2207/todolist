package com.ragha.todolist.todo.dto;

import com.ragha.todolist.todo.model.Todo;

public class TodoMapper {

    public static TodoDTO toDTO(Todo todo) {
        return TodoDTO.builder()
                .id(todo.getId())
                .title(todo.getTitle())
                .completed(todo.isCompleted())
                .build();
    }

    public static Todo toEntity(TodoDTO dto) {
        return Todo.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .completed(dto.isCompleted())
                .build();
    }
}