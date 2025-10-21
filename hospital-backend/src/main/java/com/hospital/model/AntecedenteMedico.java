package com.hospital.model;

import jakarta.persistence.*;

@Entity
@Table(name = "AntecedenteMedico")
public class AntecedenteMedico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAntecedente")
    private Long idAntecedente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "idHistoria")
    private HistoriaClinica historiaClinica;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoAntecedente tipo;

    @Column(name = "descripcion", nullable = false)
    private String descripcion;

    public AntecedenteMedico() {}

    public Long getIdAntecedente() { return idAntecedente; }
    public void setIdAntecedente(Long idAntecedente) { this.idAntecedente = idAntecedente; }

    public HistoriaClinica getHistoriaClinica() { return historiaClinica; }
    public void setHistoriaClinica(HistoriaClinica historiaClinica) { this.historiaClinica = historiaClinica; }

    public TipoAntecedente getTipo() { return tipo; }
    public void setTipo(TipoAntecedente tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}