package com.hospital.repository;

import com.hospital.model.AntecedenteMedico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AntecedenteMedicoRepository extends JpaRepository<AntecedenteMedico, Long> {
}