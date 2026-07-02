package com.ragha.todolist.todo.controller;

import com.ragha.todolist.todo.dto.TodoDTO;
import com.ragha.todolist.todo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/todos")
@Tag(name = "Todo API", description = "CRUD operations for Todo")
@RequiredArgsConstructor
public class TodoController {

    private final TodoService service;

    @PostMapping
    @Operation(summary = "Create a new todo")
    public TodoDTO create(@RequestBody TodoDTO dto) {
        return service.createTodo(dto);
    }

    @GetMapping
    @Operation(summary = "Get all todos")
    public List<TodoDTO> getAll() {
        return service.getAllTodos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get todo by ID")
    public TodoDTO getById(@PathVariable Long id) {
        return service.getTodoById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update todo")
    public TodoDTO update(@PathVariable Long id, @RequestBody TodoDTO dto) {
        return service.updateTodo(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete todo")
    public void delete(@PathVariable Long id) {
        service.deleteTodo(id);
    }
}