package com.todoapp;

import com.todoapp.repository.TaskRepository;
import com.todoapp.service.TaskService;
import com.todoapp.ui.TodoConsoleUI;

public class Main {
    public static void main(String[] args) {

        TaskRepository repository = new TaskRepository();
        TaskService service = new TaskService(repository);
        TodoConsoleUI ui = new TodoConsoleUI(service);


        ui.start();
    }
}
