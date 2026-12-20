
package com.example.to_do_list.service;

import com.example.to_do_list.model.ToDo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ToDoService {

    private final List<ToDo> todos = new ArrayList<>();

    private final AtomicLong idCounter = new AtomicLong(1);

    public ToDo addTodo(ToDo todo) {

        todo.setId(idCounter.getAndIncrement());

        todos.add(todo);

        return todo;
    }

    public List<ToDo> getAllTodos() {

        return todos;
    }
}
