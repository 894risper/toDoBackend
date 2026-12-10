package com.example.todo.repository;

import com.example.todo.model.Priority;
import com.example.todo.model.Task;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // filter by done
    List<Task> findByDone(boolean done, Sort sort);

    // filter by priority
    List <Task> findByPriority(Priority priority, Sort sort);

    // filter by both

    List<Task> findByPriorityAndDone(Priority priority, boolean done, Sort sort);
    // overdue: not done , and due before the given date
    List<Task> findByDoneFalseAndDueDateBefore(LocalDate date, Sort sort);

    // delete every finished task in one go
    long deleteByDoneTrue();

    // count tasks that are not finished
    long countByDoneFalse();


    List<Task> findByDoneAndPriority(Boolean done, Priority priority, Sort newestFirst);
}
