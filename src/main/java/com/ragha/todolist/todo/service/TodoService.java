package com.ragha.todolist.todo.service;

import com.ragha.todolist.exception.ResourceNotFoundException;
import com.ragha.todolist.todo.dto.TodoDTO;
import com.ragha.todolist.todo.dto.TodoMapper;
import com.ragha.todolist.todo.model.Todo;
import com.ragha.todolist.todo.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository repository;

    
    public TodoDTO createTodo(TodoDTO dto) {
        Todo todo = TodoMapper.toEntity(dto);
        return TodoMapper.toDTO(repository.save(todo));
    }

    
    public List<TodoDTO> getAllTodos() {
        return repository.findAll()
                .stream()
                .map(TodoMapper::toDTO)
                .collect(Collectors.toList());
    }

    
    public TodoDTO getTodoById(Long id) {
        Todo todo = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));
        return TodoMapper.toDTO(todo);
    }

    
    public TodoDTO updateTodo(Long id, TodoDTO dto) {
        Todo todo = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));

        todo.setTitle(dto.getTitle());
        todo.setCompleted(dto.isCompleted());

        return TodoMapper.toDTO(repository.save(todo));
    }

    
    public void deleteTodo(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Todo not found");
        }
        repository.deleteById(id);
    }
}
