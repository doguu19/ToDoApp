package com.todoapp.service;

import com.todoapp.model.Priority;
import com.todoapp.model.Task;
import com.todoapp.repository.TaskRepository;

import java.util.List;
import java.util.UUID;
import java.time.LocalDate;

import java.time.LocalDate;

public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public void createTask(String title, String description, Priority priority, LocalDate dueDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Hata: Görevv başlığı boş bırakılmaz!");
        }

        if (dueDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Hata: Teslim tarihi geçmiş bir tarih olamaz!");
        }

        Task newTask = new Task(title, description, priority, dueDate);
        repository.save(newTask);
        System.out.println("Sistem: Görev başarıyla oluşturuldu.");
    }

    public List<Task> getAllTasks() {
        return repository.findAll();
    }

    public void deleteTask(UUID id) {
        boolean deleted = repository.deleteById(id);
        if (!deleted) {
            throw new RuntimeException("Hata: Silinmek istenen görev bulunamadı.");

        }

    }
}
