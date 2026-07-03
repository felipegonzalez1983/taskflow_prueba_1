package com.taskflow.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Task {

    private Long id;
    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;
    @NotBlank(message = "El estado es obligatorio")
    private String estado;
    @NotBlank(message = "La prioridad es obligatoria")
    private String prioridad;
    @NotBlank(message = "El respnsable es obligatorio")
    private String responsable;
    @NotNull(message = "El disponible es obligatorio")
    private String disponible;


}
