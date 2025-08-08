package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {


    @Test
    void createTest()
    {
        Task task = new Task(1, "title", "description", TaskStatus.NEW, LocalDateTime.now().withSecond(0).withNano(0));
        Service service = new Service();
        Task task1 = service.create("title", "description");
        assertEquals(task, task1);
    }

    @Test
    void updateTest()
    {
        //Task task = new Task(1, "title", "description", TaskStatus.NEW, LocalDateTime.now().withSecond(0).withNano(0));
        Service service = new Service();
        Task task1 = service.create("title", "description");
        service.updateStatus(1, TaskStatus.IN_PROGRESS);
        assertEquals(TaskStatus.IN_PROGRESS, task1.getStatus());
    }

    @Test
    void getTest()
    {
        Service service = new Service();
        Task task1 = service.create("title1", "description");
        Task task2 = service.create("title2", "description");
        Task task3 = service.create("title3", "description");
        assertEquals(3, service.getByStatus(TaskStatus.NEW).size());
    }

    @Test
    void deleteTest()
    {
        Service service = new Service();
        Task task1 = service.create("title1", "description");
        Task task2 = service.create("title2", "description");
        Task task3 = service.create("title3", "description");
        service.delete(2);
        assertEquals(2, service.getByStatus(TaskStatus.NEW).size());
    }




}