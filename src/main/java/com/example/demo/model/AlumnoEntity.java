package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(schema = "alumno")
public class AlumnoEntity {

    @Id
    private Long id;

    @Column(name = "alumno_id")
    private String alumnoId;

    private String nombre;

    private String apellido;

    private EstadoAlumno estado;

    private Integer edad;


}
