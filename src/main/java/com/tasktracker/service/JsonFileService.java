package com.tasktracker.service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.tasktracker.model.Task;

@Service
public class JsonFileService {
    private static final String TASKS_FILE = "task.json";
    private final ObjectMapper objectMapper;
    private final AtomicInteger nextId = new AtomicInteger(1);

    public JsonFileService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public List<Task> loadTasks() {
        File file = new File(TASKS_FILE);
        if (!file.exists()) {
            saveTasks(new ArrayList<>());
            return new ArrayList<>();
        }

        try {
            return objectMapper.readValue(file, new TypeReference<List<Task>>() {
            });
        } catch (IOException e) {
            System.err.println("Error reading tasks file: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void saveTasks(List<Task> tasks) {
        try {
            objectMapper.writeValue(new File(TASKS_FILE), tasks);
        } catch (IOException exception) {
            System.err.println("Error saving tasks:" + exception.getMessage());
        }
    }

    public synchronized int getNextId(List<Task> tasks) {
        return tasks.isEmpty() ? 1
                : tasks.stream()
                        .mapToInt(Task::getId)
                        .max()
                        .orElse(0) + 1;
    }
}
