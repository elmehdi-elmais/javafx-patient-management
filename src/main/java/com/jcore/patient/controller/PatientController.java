package com.jcore.patient.controller;

import com.jcore.patient.dao.PatientDAOImpl;
import com.jcore.patient.entity.Patient;
import com.jcore.patient.service.PatientService;
import com.jcore.patient.service.PatientServiceImpl;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.Date;

public class PatientController {
    @FXML
    private TextField nomField;
    @FXML
    private TextField prenomField;
    @FXML
    private ComboBox sexeField;
    @FXML
    private DatePicker dateNaissanceField;

    @FXML
    private TextField telephoneField;

    @FXML
    private TableView<Patient> table;

    @FXML
    private TableColumn<Patient, String> idCol;
    @FXML
    private TableColumn<Patient, String> nomPrenomCol;
    @FXML
    private TableColumn<Patient, String> telephoneCol;
    @FXML
    private TableColumn<Patient, String> dateNaissanceCol;
    @FXML
    private TableColumn<Patient, String> sexeCol;


    private SimpleStringProperty name;

    PatientService patientService;

    public PatientController( ) {
        this.patientService =  new PatientServiceImpl(new PatientDAOImpl());
    }



    @FXML
    public void initialize() {
        System.out.println("intialize");
        sexeField.getItems().addAll("Homme", "Femme");
        refresh();
    }

    @FXML
    protected void handleDelete(ActionEvent event) {
        Patient PatientSelected = table.getSelectionModel().getSelectedItem();

        System.out.println(PatientSelected);
        if (PatientSelected != null) {
            table.getItems().remove(PatientSelected);
            patientService.delete(PatientSelected);
        }
    }

    @FXML
    protected void handleAnnuler(ActionEvent event) {
        clearFields();
    }
    @FXML
    protected void handleAdd(ActionEvent event) {

        String nom = nomField.getText().toString();
        String prenom = prenomField.getText().toString();
        String telephone = telephoneField.getText().toString();
        String sexe = sexeField.getSelectionModel().getSelectedItem().toString();
        LocalDate dateNaissance = dateNaissanceField.getValue();

        System.out.println(sexe);
        Patient patient = new Patient();
        patient.setNom(nom);
        patient.setPrenom(prenom);
        patient.setDateNaissance(dateNaissance);
        patient.setSexe(sexe);
        patient.setTelephone(telephone);
        patientService.create(patient);

        System.out.println("Bouton cliqué !");
        System.out.println("Nom: " + nom);
        clearFields();
        refresh();
    }

    public void refresh(){
        System.out.println("refresh");
        nomPrenomCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getPrenom()+ " "+ cellData.getValue().getNom() )
                );
        idCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getId()+"")
        );
        telephoneCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getTelephone())
        );
        dateNaissanceCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getDateNaissance().toString())
        );
        sexeCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getSexe())
        );

        ObservableList<Patient> observableList = FXCollections.observableArrayList(
         );
        for(Patient patient : patientService.findAll()){

            observableList.add(patient);
        }
        table.setItems(observableList);

    }

    private void clearFields(){
        nomField.clear();
        prenomField.clear();
        telephoneField.clear();
        sexeField.getSelectionModel().clearSelection();
        dateNaissanceField.setValue(null);
    }
}
