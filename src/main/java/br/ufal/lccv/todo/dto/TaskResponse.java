package br.ufal.lccv.todo.dto;

import br.ufal.lccv.todo.model.Task;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public record TaskResponse (
    TaskType type,
     String title,
     String description,
     OffsetDateTime event_time,
    Boolean done
){

    public TaskResponse (Task task) {
        this(task.getType(), task.getTitle(), task.getDescription(), task.getEvent_time(),  task.getDone());
    }
}
