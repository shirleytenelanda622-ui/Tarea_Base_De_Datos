module com.example.tareabasededatos {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.tareabasededatos to javafx.fxml;
    exports com.example.tareabasededatos;
}