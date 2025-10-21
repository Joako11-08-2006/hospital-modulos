package com.hospital.controller;

import com.hospital.dto.PacienteRequest;
import com.hospital.model.HistoriaClinica;
import com.hospital.model.Paciente;
import com.hospital.repository.HistoriaClinicaRepository;
import com.hospital.repository.PacienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pacientes")
@CrossOrigin(origins = "http://localhost:5173")
public class PacienteController {

    private final PacienteRepository pacienteRepository;
    private final HistoriaClinicaRepository historiaClinicaRepository;

    public PacienteController(PacienteRepository pacienteRepository, HistoriaClinicaRepository historiaClinicaRepository) {
        this.pacienteRepository = pacienteRepository;
        this.historiaClinicaRepository = historiaClinicaRepository;
    }

    @GetMapping
    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> obtener(@PathVariable Long id) {
        return pacienteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody PacienteRequest req) {
        Optional<Paciente> existente = pacienteRepository.findByDni(req.dni);
        if (existente.isPresent()) {
            return ResponseEntity.status(409).body("DNI ya registrado");
        }
        Paciente p = new Paciente();
        p.setDni(req.dni);
        p.setNombres(req.nombres);
        p.setApellidos(req.apellidos);
        p.setFechaNacimiento(req.fechaNacimiento);
        p.setSexo(req.sexo);
        p.setDireccion(req.direccion);
        p.setTelefono(req.telefono);
        p.setCorreo(req.correo);
        p.setEstado("ACTIVO");
        Paciente guardado = pacienteRepository.save(p);

        HistoriaClinica hc = new HistoriaClinica();
        hc.setPaciente(guardado);
        hc.setObservaciones("");
        historiaClinicaRepository.save(hc);

        return ResponseEntity.ok(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody PacienteRequest req) {
        return pacienteRepository.findById(id).map(p -> {
            p.setNombres(req.nombres);
            p.setApellidos(req.apellidos);
            p.setFechaNacimiento(req.fechaNacimiento);
            p.setSexo(req.sexo);
            p.setDireccion(req.direccion);
            p.setTelefono(req.telefono);
            p.setCorreo(req.correo);
            pacienteRepository.save(p);
            return ResponseEntity.ok(p);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> inactivar(@PathVariable Long id) {
        return pacienteRepository.findById(id).map(p -> {
            p.setEstado("INACTIVO");
            pacienteRepository.save(p);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}