package com.example.todo.controller;

import com.example.todo.model.Priority;
import com.example.todo.model.Task;
import com.example.todo.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public List<Task> findAll(@RequestParam(required = false) LocalDate start, @RequestParam(required = false) Boolean done,
                              @RequestParam(required = false) Priority priority) {
        return taskService.findAll(done, priority);
    }
    // GET /tasks/overdue
    @GetMapping ("/overdue")
    public List <Task> findOverdue(){
        return taskService.findOverdue();
    }
    // GET /tasks/pending-count
    @GetMapping("/pending-count")
    public Map<String, Long> pendingCount() {
        return Map.of("pending", taskService.countPending());
    }

    // GET /tasks/1
    @GetMapping("/{id}")
    public Task findById(@PathVariable Long id) {
        return taskService.findById(id);
    }

    // POST /tasks
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task create( @Valid @RequestBody Task task) {
        return taskService.create(task);
    }

    // PUT /tasks/1
    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @Valid @RequestBody Task updated) {
        return taskService.update(id, updated);
    }

    // PATCH /tasks/1/done
    @PatchMapping("/{id}/done")
    public Task markDone(@PathVariable Long id) {
        return taskService.setDone(id, true);
    }

    // PATCH /tasks/1/undone
    @PatchMapping("/{id}/undone")
    public Task markUndone(@PathVariable Long id) {
        return taskService.setDone(id, false);
    }

    // DELETE /tasks/completed
    @DeleteMapping("/completed")
    public Map<String, Long> deleteCompleted() {
        return Map.of("deleted", taskService.deleteCompleted());
    }

    // DELETE /tasks/1
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        taskService.delete(id);
    }

}
