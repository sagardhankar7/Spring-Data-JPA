package com.example.todocrud.services;

import com.example.todocrud.entity.Todo;
import com.example.todocrud.entity.Users;
import com.example.todocrud.repository.ToDoRepository;
import com.example.todocrud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TodoServices {

    @Autowired
    UserServices userServices;
    
    @Autowired
    ToDoRepository toDoRepository;
    
    @Autowired
    UserRepository userRepository;

    public Todo getTodoById(Long todoId){
        return toDoRepository.findById(todoId).get();
    }

    public void addTodo(Long userId, Todo todo){
        Users user = userServices.getUserById(userId);
        user.getTodoList().add(todo);
        userRepository.save(user);
        toDoRepository.save(todo);
    }

    public void toggleTodoCompleted(Long todoId){
        Todo todo = this.getTodoById(todoId);
        todo.setCompleted(!todo.getCompleted());
        toDoRepository.save(todo);
    }

    public void updateTodo(Todo todo) { 
        toDoRepository.save(todo);
    }

    public void deleteTodo(Long userId,Long todoId){ 
        Users user = userServices.getUserById(userId);
        List<Todo> list = user.getTodoList();

        for (int i=0; i< list.size(); i++) {
            Todo todo = user.getTodoList().get(i);
            if (todo.getId()==todoId) user.getTodoList().remove(i);
        }

        userRepository.save(user);
        toDoRepository.deleteById(todoId);
    }

}
