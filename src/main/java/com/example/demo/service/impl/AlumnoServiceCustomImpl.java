package com.example.demo.service.impl;

import com.example.demo.controller.dto.PromedioSexoDTO;
import com.example.demo.service.AlumnoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.math.BigDecimal;
import java.util.List;

@RequiredArgsConstructor
@Service
public class AlumnoServiceCustomImpl implements AlumnoServiceSql{
    private final AlumnoRepository alumnoRepository;

    public BigDecimal obtenerPromedioEdad() {
        return alumnoRepository.obtenerPromedioEdad();
    }

    @Override
    public Flux<PromedioSexoDTO> obtenerPromedioEdadPorSexo() {
        return Flux.fromIterable(
                alumnoRepository.obtenerPromedioEdadPorSexo()
        ).subscribeOn(Schedulers.boundedElastic());
    }


}
