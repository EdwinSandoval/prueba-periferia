package com.example.demo.service;

import com.example.demo.controller.dto.PromedioSexoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class AlumnoRepository {
    private final JdbcTemplate jdbcTemplate;

    public BigDecimal obtenerPromedioEdad() {
        return jdbcTemplate.queryForObject(
                "EXEC dbo.spPromedioEdad",
                BigDecimal.class
        );
    }
    public List<PromedioSexoDTO> obtenerPromedioEdadPorSexo() {
        return jdbcTemplate.query(
                "EXEC dbo.spPromedioEdadSexo",
                (rs, rowNum) -> new PromedioSexoDTO(
                        rs.getString("sexo"),
                        rs.getBigDecimal("promedio_edad")
                )
        );
    }

}
