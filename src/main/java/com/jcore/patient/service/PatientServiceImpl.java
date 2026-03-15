package com.jcore.patient.service;

import com.jcore.patient.dao.PatientDAOImpl;
import com.jcore.patient.entity.Patient;

import java.util.List;

public class PatientServiceImpl implements PatientService {

    private PatientDAOImpl patientDAO;
    public PatientServiceImpl(PatientDAOImpl patientDAO) {
        this.patientDAO = patientDAO;
    }
    @Override
    public void create(Patient patient) {
        this.patientDAO.save(patient);
    }

    @Override
    public Patient findById(int id) {
        return null;
    }

    @Override
    public List<Patient> findAll() {
        return this.patientDAO.findAll();
    }

    @Override
    public void delete(Patient patient) {
        this.patientDAO.delete(patient);
    }

    @Override
    public void update(Patient patient) {
        this.patientDAO.update(patient);
    }
}
