package com.todoapp.ui;

import com.todoapp.model.Priority;
import com.todoapp.model.Task;
import com.todoapp.service.TaskService;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class TodoConsoleUI {
    private final TaskService taskService;
    private final Scanner scanner;

    public TodoConsoleUI(TaskService taskService) {
        this.taskService = taskService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- ToDo Uygulaması ---");
            System.out.println("1. Yeni Görev Ekle");
            System.out.println("2. Görevleri Listele");
            System.out.println("3. Görev Sil");
            System.out.println("0. Çıkış");
            System.out.print("Seçiminiz: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1": addTask(); break;
                case "2": listTasks(); break;
                case "3": deleteTask(); break;
                case "0": System.out.println("Güle güle!"); return;
                default: System.out.println("Geçersiz seçim!");
            }
        }
    }

    private void addTask() {
        try {
            System.out.print("Başlık: ");
            String title = scanner.nextLine();
            System.out.print("Açıklama: ");
            String desc = scanner.nextLine();
            System.out.print("Öncelik (LOW, MEDIUM, HIGH): ");
            Priority priority = Priority.valueOf(scanner.nextLine().toUpperCase());
            System.out.print("Teslim Tarihi (YYYY-AA-GG): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            taskService.createTask(title, desc, priority, date);
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }

    private void listTasks() {
        var tasks = taskService.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("Henüz kayıtlı görev yok.");
        } else {
            System.out.println("\n--- GÖREV LİSTESİ ---");
            tasks.forEach(t -> System.out.println("ID: " + t.getId() + " | Başlık: " + t.getTitle() + " | Durum: " + t.getStatus()));
        }
    }

    private void deleteTask() {
        System.out.print("Silinecek Görev ID'sini girin: ");
        try {
            UUID id = UUID.fromString(scanner.nextLine());
            taskService.deleteTask(id);
            System.out.println("Sistem: Görev başarıyla silindi.");
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}