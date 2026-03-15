package com.jcore.patient.dao;

import com.jcore.patient.config.DatabaseConnection;
import com.jcore.patient.entity.Patient;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PatientDAOImpl implements PatientDAO{

    @Override
    public Patient save(Patient patient) {
        String sql = "INSERT INTO patient (nom, prenom, telephone, sexe, date_naissance) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, patient.getNom());
            ps.setString(2, patient.getPrenom());
            ps.setString(3, patient.getTelephone());
            ps.setString(4, patient.getSexe());
            ps.setString((5), patient.getDateNaissance().toString());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println(rs.getLong(1));
                //patient.setId(rs.getLong(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patient;

    }

    @Override
    public Optional<Patient> findById(Long id) {
        String sql = "select * from  patient where id = ?";
        Patient patient;
        patient = new Patient();
        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, id);
            ResultSet resultSet = ps.executeQuery();
            patient.setNom(resultSet.getString("nom"));
            patient.setSexe(resultSet.getString("sexe"));
            patient.setTelephone(resultSet.getString("telephone"));
            patient.setDateNaissance(resultSet.getDate("dateNaissance").toLocalDate());
        }   catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.of(patient);
    }

    @Override
    public List<Patient> findAll() {
        String sql = "select * from  patient";
        List<Patient> patientList = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ResultSet resultSet = ps.executeQuery();
            while (resultSet.next()){

                int id = resultSet.getInt("id");
                String nom = resultSet.getString("nom");
                String prenom = resultSet.getString("prenom");
                String telephone = resultSet.getString("telephone");
                String sexe = resultSet.getString("sexe");
                Date dateNaissanceRow = resultSet.getDate("date_naissance");
                LocalDate dateNaissance = LocalDate.now();
                if(dateNaissanceRow != null){
                    dateNaissance =  dateNaissanceRow.toLocalDate();
                }
                Patient patient = new Patient(nom, prenom, telephone, dateNaissance, sexe);
                patient.setId(id);
                patientList.add(patient);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patientList;
    }


    @Override
    public Patient update(Patient patient) {

        String sql = "UPDATE patient SET nom=?, prenom=?, telephone=?, sexe=?, date_naissance=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, patient.getNom());
            ps.setString(2, patient.getPrenom());
            ps.setString(3, patient.getTelephone());
            ps.setString(4, patient.getSexe());
            ps.setDate(5, Date.valueOf(patient.getDateNaissance()));
            ps.setLong(6, patient.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patient;
    }

    @Override
    public void delete(Patient patient) {

        String sql = "DELETE FROM patient WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, patient.getId());
            System.out.println(patient.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
