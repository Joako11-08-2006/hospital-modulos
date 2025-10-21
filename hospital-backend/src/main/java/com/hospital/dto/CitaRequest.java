package com.hospital.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class CitaRequest {
    public Long idPaciente;
    public Long idMedico;
    public LocalDate fecha;
    public LocalTime hora;
    public String motivo;
}