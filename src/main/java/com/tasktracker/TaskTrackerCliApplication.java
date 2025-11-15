package com.tasktracker;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.tasktracker.service.TaskService;

@SpringBootApplication
public class TaskTrackerCliApplication implements CommandLineRunner {
	private final TaskService taskService;

	public TaskTrackerCliApplication(TaskService taskService) {
		this.taskService = taskService;
	}

	public static void main(String[] args) {
		SpringApplication.run(TaskTrackerCliApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (args.length == 0) {
			printUsage();
			return;
		}
		String command = args[0];
		taskService.executeCommand(command, args);
	}

	private void printUsage() {
		System.out.println("Task Tracker CLI");
		System.out.println("Usage:");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar add \"task description\"");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar update id \"new description\"");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar delete id");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar mark-in-progress id");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar mark-done id");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar list");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar list todo");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar list in-progress");
		System.out.println("  java -jar task-tracker-cli-0.0.1-SNAPSHOT.jar list done");
	}

}
