module com.jcore.patient {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.jcore.patient to javafx.fxml;
    exports com.jcore.patient;
    exports com.jcore.patient.controller;
    opens com.jcore.patient.controller to javafx.fxml;




}