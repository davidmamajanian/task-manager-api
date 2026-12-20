package com.teamtask.controller;

import com.teamtask.exception.ResourceNotFoundException;
import com.teamtask.model.Priority;
import com.teamtask.model.Status;
import com.teamtask.model.Task;
import com.teamtask.repository.ProjectRepository;
import com.teamtask.repository.TaskRepository;
import com.teamtask.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskController(
            TaskRepository taskRepository,
            ProjectRepository projectRepository,
            UserRepository userRepository
    ) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task title is required.");
        }
        if (task.getProjectId() == null) {
            throw new IllegalArgumentException("projectId is required.");
        }
        if (!projectRepository.existsById(task.getProjectId())) {
            throw new ResourceNotFoundException("Project not found with id: " + task.getProjectId());
        }
        if (task.getAssigneeId() != null && !userRepository.existsById(task.getAssigneeId())) {
            throw new ResourceNotFoundException("User not found with id: " + task.getAssigneeId());
        }
        if (task.getPriority() == null) {
            task.setPriority(Priority.MEDIUM);
        }
        if (task.getStatus() == null) {
            task.setStatus(Status.TODO);
        }
        task.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskRepository.save(task));
    }

    // Read all tasks OR filter by projectId and/or assigneeId
    @GetMapping
    public List<Task> getTasks(
            @RequestParam(required = false) Long projectId,
            @RequestParam(required = false) Long assigneeId
    ) {
        if (projectId != null && assigneeId != null) {
            return taskRepository.findByProjectIdAndAssigneeId(projectId, assigneeId);
        }
        if (projectId != null) {
            return taskRepository.findByProjectId(projectId);
        }
        if (assigneeId != null) {
            return taskRepository.findByAssigneeId(assigneeId);
        }
        return taskRepository.findAll();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updated) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        if (updated.getTitle() != null && !updated.getTitle().isBlank()) {
            existing.setTitle(updated.getTitle());
        }
        if (updated.getDescription() != null) {
            existing.setDescription(updated.getDescription());
        }
        if (updated.getPriority() != null) {
            existing.setPriority(updated.getPriority());
        }
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        if (updated.getProjectId() != null) {
            if (!projectRepository.existsById(updated.getProjectId())) {
                throw new ResourceNotFoundException("Project not found with id: " + updated.getProjectId());
            }
            existing.setProjectId(updated.getProjectId());
        }
        if (updated.getAssigneeId() != null) {
            if (!userRepository.existsById(updated.getAssigneeId())) {
                throw new ResourceNotFoundException("User not found with id: " + updated.getAssigneeId());
            }
            existing.setAssigneeId(updated.getAssigneeId());
        }
        return taskRepository.save(existing);
    }

    // Required assignment example: PUT /api/tasks/{taskId}/status?value=DONE
    @PutMapping("/{taskId}/status")
    public Task updateStatus(
            @PathVariable Long taskId,
            @RequestParam String value
    ) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        try {
            task.setStatus(Status.valueOf(value.trim().toUpperCase()));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid status: " + value + ". Allowed: TODO, IN_PROGRESS, DONE.");
        }
        return taskRepository.save(task);
    }

    // Update task priority: PUT /api/tasks/{taskId}/priority?value=HIGH
    @PutMapping("/{taskId}/priority")
    public Task updatePriority(
            @PathVariable Long taskId,
            @RequestParam String value
    ) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        try {
            task.setPriority(Priority.valueOf(value.trim().toUpperCase()));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid priority: " + value + ". Allowed: HIGH, MEDIUM, LOW.");
        }
        return taskRepository.save(task);
    }

    // Assign task to a user: PUT /api/tasks/{taskId}/assign?userId=1
    @PutMapping("/{taskId}/assign")
    public Task assignTask(
            @PathVariable Long taskId,
            @RequestParam Long userId
    ) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        task.setAssigneeId(userId);
        return taskRepository.save(task);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteTask(@PathVariable Long id) {
        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task not found with id: " + id);
        }
        taskRepository.deleteById(id);
        return Map.of("message", "Task deleted successfully", "id", String.valueOf(id));
    }
}
