package com.ragha.todolist.todo.repository;

import com.ragha.todolist.todo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
