package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Service implements ITaskService{


    private HashMap<Integer, Task>  tasks = new HashMap<>();
    private int id = 1;

    @Override
    public Task create(String title, String description) {
        if(title == null || description == null)
        {
            throw new IllegalArgumentException("Неверный Заголовок или описание");
        }
        Task task = new Task(id, title, description,TaskStatus.NEW, LocalDateTime.now().withSecond(0).withNano(0));
        tasks.put(task.getId(), task);
        id++;
        return task;
    }

    @Override
    public void updateStatus(int taskId, TaskStatus newStatus) {

        if(taskId == 0 || newStatus == null)
        {
            throw new IllegalArgumentException("Неверный ID или статус");

        }
        if(tasks.containsKey(taskId))
        {
            Task newTask = tasks.get(taskId);
            if(newTask.getStatus().equals(TaskStatus.NEW))
            {
                newTask.setStatus(TaskStatus.IN_PROGRESS);
                tasks.put(taskId,newTask);
            } else if (newTask.getStatus().equals(TaskStatus.IN_PROGRESS)) {
                newTask.setStatus(TaskStatus.DONE);
                tasks.put(taskId,newTask);
            }
            else {
                System.out.println("Статус нельзя изменить");
            }
        }
    }

    @Override
    public List<Task> getByStatus(TaskStatus status) {
        if (status == null )
        {
            throw new IllegalArgumentException("Неверный статус");
        }
        List<Task> result = new ArrayList<>();
        for(Map.Entry<Integer,Task> entry: tasks.entrySet())
        {
            if(entry.getValue().getStatus().equals(status))
            {
                result.add(entry.getValue());
            }
        }
        return result;
    }

    @Override
    public void delete(int taskId) {
        if(!tasks.containsKey(taskId) || taskId == 0)
        {
            throw new IllegalArgumentException("Неверный ID");
        }
        tasks.remove(taskId);

    }
}
