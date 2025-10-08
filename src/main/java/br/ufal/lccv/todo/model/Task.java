package br.ufal.lccv.todo.model;

import br.ufal.lccv.todo.dto.TaskType;
import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
@Entity(name = "Task")
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TaskType type;
    private String description;
    private String title;
    private OffsetDateTime event_time;
    private Boolean done = false;
    private OffsetDateTime created = OffsetDateTime.now();


}
