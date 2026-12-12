package com.dinod.todo.repository;

import com.dinod.todo.entity.Task;
import com.dinod.todo.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);

    List<Task> findAllByOrderByCreatedAtDesc();
}
