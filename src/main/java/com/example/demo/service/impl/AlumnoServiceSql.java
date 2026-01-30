package com.example.demo.service.impl;

import com.example.demo.controller.dto.PromedioSexoDTO;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;
import java.util.List;

public interface AlumnoServiceSql {
    BigDecimal obtenerPromedioEdad();
    Flux<PromedioSexoDTO> obtenerPromedioEdadPorSexo();
}
