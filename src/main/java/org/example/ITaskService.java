package org.example;

import java.util.List;

public interface ITaskService
{
    Task create(String title, String description);
    void updateStatus(int taskId, TaskStatus newStatus);
    List<Task> getByStatus(TaskStatus status);
    void delete(int taskId);
}
