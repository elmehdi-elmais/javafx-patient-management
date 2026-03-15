package com.jcore.patient.controller;

import com.jcore.patient.dao.PatientDAOImpl;
import com.jcore.patient.entity.Patient;
import com.jcore.patient.service.PatientService;
import com.jcore.patient.service.PatientServiceImpl;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.Optional;

public class PatientController {

    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private TextField telephoneField;
    @FXML private ComboBox<String> sexeField;
    @FXML private DatePicker dateNaissanceField;

    @FXML private TableView<Patient> table;
    @FXML private TableColumn<Patient, String> idCol;
    @FXML private TableColumn<Patient, String> nomPrenomCol;
    @FXML private TableColumn<Patient, String> telephoneCol;
    @FXML private TableColumn<Patient, String> dateNaissanceCol;
    @FXML private TableColumn<Patient, String> sexeCol;

    private final PatientService patientService;

    public PatientController() {
        patientService = new PatientServiceImpl(new PatientDAOImpl());
    }

    @FXML
    public void initialize() {

        sexeField.getItems().addAll("Homme", "Femme");

        initTable();

        table.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, patient) -> fillFields(patient)
        );

        refresh();
    }

    // ================= TABLE =================

    private void initTable() {

        idCol.setCellValueFactory(data ->
                new SimpleStringProperty(String.valueOf(data.getValue().getId()))
        );

        nomPrenomCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPrenom() + " " + data.getValue().getNom())
        );

        telephoneCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTelephone())
        );

        dateNaissanceCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getDateNaissance().toString())
        );

        sexeCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getSexe())
        );
    }

    private void refresh() {
        table.setItems(FXCollections.observableArrayList(patientService.findAll()));
    }

    // ================= CRUD =================

    @FXML
    private void handleAdd() {

        if (!validateFields()) return;

        Patient patient = buildPatientFromFields();

        patientService.create(patient);

        clearFields();
        refresh();
    }

    @FXML
    private void handleUpdate() {

        Patient selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showWarning("Veuillez sélectionner un patient.");
            return;
        }

        if (!validateFields()) return;

        updatePatientFromFields(selected);

        patientService.update(selected);

        refresh();
    }

    @FXML
    private void handleDelete() {

        Patient selected = table.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showWarning("Veuillez sélectionner un patient.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText("Supprimer patient ?");
        alert.setContentText("Voulez-vous vraiment supprimer ce patient ?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            patientService.delete(selected);
            refresh();
        }
    }

    @FXML
    private void handleAnnuler() {
        clearFields();
    }

    // ================= HELPERS =================

    private void fillFields(Patient patient) {

        if (patient == null) return;

        nomField.setText(patient.getNom());
        prenomField.setText(patient.getPrenom());
        telephoneField.setText(patient.getTelephone());
        sexeField.setValue(patient.getSexe());
        dateNaissanceField.setValue(patient.getDateNaissance());
    }

    private Patient buildPatientFromFields() {

        Patient patient = new Patient();

        patient.setNom(nomField.getText());
        patient.setPrenom(prenomField.getText());
        patient.setTelephone(telephoneField.getText());
        patient.setSexe(sexeField.getValue());
        patient.setDateNaissance(dateNaissanceField.getValue());

        return patient;
    }

    private void updatePatientFromFields(Patient patient) {

        patient.setNom(nomField.getText());
        patient.setPrenom(prenomField.getText());
        patient.setTelephone(telephoneField.getText());
        patient.setSexe(sexeField.getValue());
        patient.setDateNaissance(dateNaissanceField.getValue());
    }

    private boolean validateFields() {

        if (
                nomField.getText().trim().isEmpty() ||
                        prenomField.getText().trim().isEmpty() ||
                        telephoneField.getText().trim().isEmpty() ||
                        sexeField.getValue() == null ||
                        dateNaissanceField.getValue() == null
        ) {
            showError("Veuillez remplir tous les champs.");
            return false;
        }

        return true;
    }

    private void clearFields() {

        nomField.clear();
        prenomField.clear();
        telephoneField.clear();
        sexeField.getSelectionModel().clearSelection();
        dateNaissanceField.setValue(null);
    }

    private void showError(String message) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showWarning(String message) {

        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Attention");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}