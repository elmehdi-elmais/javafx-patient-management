package com.jcore.patient.service;

import com.jcore.patient.entity.Patient;

import java.util.List;

public interface PatientService {

    public void create(Patient patient);
    public Patient findById(int id);
    public List<Patient> findAll();
    public void delete(Patient patient);
    public void update(Patient patient);
}
