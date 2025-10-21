package com.hospital.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "HistoriaClinica")
public class HistoriaClinica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idHistoria")
    private Long idHistoria;

    @JsonManagedReference
    @OneToOne
    @JoinColumn(name = "idPaciente", nullable = false)
    private Paciente paciente;

    @Column(name = "fechaApertura", nullable = false)
    private LocalDate fechaApertura = LocalDate.now();

    @Column(name = "observaciones")
    private String observaciones;

    public HistoriaClinica() {}

    public Long getIdHistoria() { return idHistoria; }
    public void setIdHistoria(Long idHistoria) { this.idHistoria = idHistoria; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public LocalDate getFechaApertura() { return fechaApertura; }
    public void setFechaApertura(LocalDate fechaApertura) { this.fechaApertura = fechaApertura; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}