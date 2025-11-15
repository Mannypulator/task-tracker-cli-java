# Task Tracker CLI

A simple command-line interface (CLI) application for managing tasks, built with Spring Boot and Java 21.

## Features

- ✨ Add, update, and delete tasks
- 📋 List all tasks or filter by status
- 🔄 Track task status (todo, in-progress, done)
- 💾 Persistent storage using JSON
- ⚡ Fast and lightweight CLI

## Prerequisites

- Java 21 or higher
- Maven 3.6+

## Installation

1. Clone the repository:

```bash
git clone https://github.com/yourusername/task-tracker-cli.git
cd task-tracker-cli
```

2. Build the project:

```bash
./mvnw clean package
```

3. Make the convenience script executable (optional):

```bash
chmod +x task-cli
```

## Usage

### Using the convenience script:

```bash
./task-cli <command> [arguments]
```

### Using the JAR directly:

```bash
java -jar target/task-tracker-cli-0.0.1-SNAPSHOT.jar <command> [arguments]
```

## Available Commands

### Add a new task

```bash
./task-cli add "Task description"
```

Example:

```bash
./task-cli add "Buy groceries"
```

### Update a task

```bash
./task-cli update <task-id> "New description"
```

Example:

```bash
./task-cli update 1 "Buy groceries and cook dinner"
```

### Delete a task

```bash
./task-cli delete <task-id>
```

Example:

```bash
./task-cli delete 1
```

### Mark task as in-progress

```bash
./task-cli mark-in-progress <task-id>
```

Example:

```bash
./task-cli mark-in-progress 1
```

### Mark task as done

```bash
./task-cli mark-done <task-id>
```

Example:

```bash
./task-cli mark-done 1
```

### List all tasks

```bash
./task-cli list
```

### List tasks by status

```bash
./task-cli list <status>
```

Available statuses: `todo`, `in-progress`, `done`

Examples:

```bash
./task-cli list todo
./task-cli list in-progress
./task-cli list done
```

## Example Workflow

```bash
# Add some tasks
./task-cli add "Buy groceries"
./task-cli add "Write project documentation"
./task-cli add "Submit assignment"

# List all tasks
./task-cli list

# Mark a task as in-progress
./task-cli mark-in-progress 1

# List in-progress tasks
./task-cli list in-progress

# Mark a task as done
./task-cli mark-done 1

# List completed tasks
./task-cli list done

# Update a task
./task-cli update 2 "Write comprehensive project documentation"

# Delete a task
./task-cli delete 3
```

## Project Structure

```
task-tracker-cli/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── tasktracker/
│   │   │           ├── TaskTrackerCliApplication.java
│   │   │           ├── model/
│   │   │           │   ├── Task.java
│   │   │           │   └── TaskStatus.java
│   │   │           └── service/
│   │   │               ├── JsonFileService.java
│   │   │               └── TaskService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── tasktracker/
│                   └── TaskTrackerCliApplicationTests.java
├── task.json (auto-generated when first task is added)
├── task-cli (convenience script)
├── pom.xml
└── README.md
```

## Technologies Used

- **Java 21**: Programming language
- **Spring Boot 3.5.7**: Application framework
- **Jackson**: JSON serialization/deserialization
- **Maven**: Build and dependency management

## Data Storage

Tasks are stored in a `task.json` file in the project root directory. The file is automatically created when you add your first task.

### Task Properties

Each task contains the following properties:

- `id`: Unique identifier (auto-generated)
- `description`: Task description
- `status`: Current status (todo, in-progress, or done)
- `createdAt`: Timestamp when the task was created
- `updatedAt`: Timestamp when the task was last modified

## Development

### Running tests

```bash
./mvnw test
```

### Building without tests

```bash
./mvnw clean package -DskipTests
```

### Running in development mode

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments="<command> <args>"
```

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is open source and available under the [MIT License](LICENSE).

## Project Roadmap

https://roadmap.sh/projects/task-tracker

## Author

Your Name - [GitHub Profile](https://github.com/yourusername)

## Acknowledgments

- Built as part of the [roadmap.sh](https://roadmap.sh) backend project ideas
- Thanks to the Spring Boot community for excellent documentation
