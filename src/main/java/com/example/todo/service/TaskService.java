package com.example.todo.service;

import com.example.todo.model.Priority;
import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    public TaskService (TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    // Both filters are optional (null means do not filter on this)

    public List<Task> findAll(Boolean done, Priority priority) {
        Sort newestFirst = Sort.by(Sort.Direction.DESC, "createdAt");


        if (done != null && priority != null) {
            return taskRepository.findByDoneAndPriority(done, priority, newestFirst);
        }
        if (done !=null) {
            return taskRepository.findByDone(done, newestFirst);
        }
        if (priority != null) {
            return taskRepository.findByPriority(priority, newestFirst);
        }
        return taskRepository.findAll(newestFirst);

    }
    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Task " + id + " not found"

                ));
    }
    public List<Task> findOverdue() {
        return taskRepository.findByDoneFalseAndDueDateBefore(
                LocalDate.now(), Sort.by("dueDate").ascending());
    }
    public long countPending(){
        return taskRepository.countByDoneFalse();
    }
    // CREATE

    public Task create(Task task) {
        task.setId(null);
        return taskRepository.save(task);
    }
    // ---------- UPDATE ----------

    public Task update(Long id, Task updated) {
        Task existing = findById(id);   // 404 if missing

        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setDueDate(updated.getDueDate());
        if (updated.getPriority() != null) {
            existing.setPriority(updated.getPriority());
        }
        // "done" is NOT changed here. Use setDone() so a normal edit
        // can never un-complete a task by accident.
        return taskRepository.save(existing);
    }

    public Task setDone(Long id, boolean done) {
        Task existing = findById(id);   // 404 if missing
        existing.setDone(done);
        return taskRepository.save(existing);
    }

    // ---------- DELETE ----------

    public void delete(Long id) {
        findById(id);   // 404 if missing
        taskRepository.deleteById(id);
    }

    @Transactional
    public long deleteCompleted() {
        return taskRepository.deleteByDoneTrue();
    }

}
