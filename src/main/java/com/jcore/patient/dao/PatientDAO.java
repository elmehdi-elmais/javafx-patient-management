package com.jcore.patient.dao;

import com.jcore.patient.entity.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientDAO {

    Patient save(Patient patient);


    Optional<Patient> findById(Long id);
    List<Patient> findAll();

    Patient update(Patient patient);

    void delete(Patient patient);
}
