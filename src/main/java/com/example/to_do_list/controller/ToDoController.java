
package com.example.to_do_list.controller;

import com.example.to_do_list.model.ToDo;
import com.example.to_do_list.service.ToDoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class ToDoController {

    private final ToDoService todoService;

    public ToDoController(ToDoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    public ToDo addTodo(@RequestBody ToDo todo) {

        return todoService.addTodo(todo);
    }

    @GetMapping
    public List<ToDo> getAllTodos() {

        return todoService.getAllTodos();
    }
}
