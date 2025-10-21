package com.hospital.controller;

import com.hospital.dto.ActualizarEstadoCitaRequest;
import com.hospital.dto.CitaRequest;
import com.hospital.dto.ReprogramarCitaRequest;
import com.hospital.model.Cita;
import com.hospital.model.EstadoCita;
import com.hospital.model.Medico;
import com.hospital.model.Paciente;
import com.hospital.repository.CitaRepository;
import com.hospital.repository.MedicoRepository;
import com.hospital.repository.PacienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@CrossOrigin(origins = "http://localhost:5173")
public class CitaController {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    public CitaController(CitaRepository citaRepository, PacienteRepository pacienteRepository, MedicoRepository medicoRepository) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
    }

    @GetMapping
    public List<Cita> listar(@RequestParam(value = "estado", required = false) EstadoCita estado) {
        if (estado != null) {
            return citaRepository.findByEstado(estado);
        }
        return citaRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> agendar(@RequestBody CitaRequest req) {
        Paciente paciente = pacienteRepository.findById(req.idPaciente).orElse(null);
        Medico medico = medicoRepository.findById(req.idMedico).orElse(null);
        if (paciente == null || medico == null) {
            return ResponseEntity.badRequest().body("Paciente o Médico inexistente");
        }
        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFecha(req.fecha);
        cita.setHora(req.hora);
        cita.setMotivo(req.motivo);
        cita.setEstado(EstadoCita.PROGRAMADA);
        return ResponseEntity.ok(citaRepository.save(cita));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(@PathVariable Long id, @RequestBody ActualizarEstadoCitaRequest req) {
        return citaRepository.findById(id).map(c -> {
            c.setEstado(req.estado);
            return ResponseEntity.ok(citaRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/reprogramar")
    public ResponseEntity<?> reprogramar(@PathVariable Long id, @RequestBody ReprogramarCitaRequest req) {
        return citaRepository.findById(id).map(c -> {
            c.setFecha(req.fecha);
            c.setHora(req.hora);
            c.setEstado(EstadoCita.PROGRAMADA);
            return ResponseEntity.ok(citaRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }
}