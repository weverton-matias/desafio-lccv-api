package br.ufal.lccv.todo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


import java.time.OffsetDateTime;

public record TaskRequest (
    @NotNull(message = "Tipo obrigatório")
    TaskType type,

    @NotBlank(message = "Título obrigatótio")
    String title,

    @NotBlank(message = "descrição obrigatótia")
    String description,

    @NotNull(message = "Data da atividade obrigatótia")
    OffsetDateTime event_time
){}