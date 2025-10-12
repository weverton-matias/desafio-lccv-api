package br.ufal.lccv.todo.service;

import br.ufal.lccv.todo.dto.TaskRequest;
import br.ufal.lccv.todo.model.Task;
import br.ufal.lccv.todo.repository.TaskRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repository;

    public Task create(TaskRequest taskRequest) {
        Task task = new Task();
        task.setType(taskRequest.type());
        task.setTitle(taskRequest.title());
        task.setDescription(taskRequest.description());
        task.setEvent_time(taskRequest.event_time());
        task.setDone(taskRequest.done());
        return repository.save(task);
    }

    public Task findById (Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found"));
    }

    public void deleteById (Long id) {
        if(!repository.existsById(id)) throw new ResourceNotFoundException("Task not found");
        repository.deleteById(id);    
    }

    public List<Task> findAll() {
        return repository.findAll();
    }

}
