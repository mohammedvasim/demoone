package com.example.todoapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todoapp.model.Todo;
import com.example.todoapp.repository.TodoRepository;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    
    @Autowired
    public TodoRepository todoRepository;


    //get all todos
    @GetMapping
    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    //add new todo
    @PostMapping
    public Todo createTodo(@RequestBody Todo todo){
        return todoRepository.save(todo);
    }

    //Get todo by id
    @GetMapping("/{id}")
    public Optional<Todo> getTododById(@PathVariable Long id){
        return todoRepository.findById(id);
    }


    //update todo
    @PutMapping("/{id}")
    public Todo updateTodo(@PathVariable Long id, @RequestBody Todo updateTodo){
        return todoRepository.findById(id)
        .map(todo->{
            todo.setTitle(updateTodo.getTitle());
            todo.setCompleted(updateTodo.isCompleted());
            return todoRepository.save(todo);
        })
        .orElseGet(()->{
            updateTodo.setId(id);
            return todoRepository.save(updateTodo);
        });
    }

    //delete todo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
