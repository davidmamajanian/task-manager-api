package com.teamtask.repository;

import com.teamtask.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // Filtering required by the task: by project_id and assignee_id
    List<Task> findByProjectId(Long projectId);
    List<Task> findByAssigneeId(Long assigneeId);
    List<Task> findByProjectIdAndAssigneeId(Long projectId, Long assigneeId);
}
