module com.mycompany.atividade9 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.atividade9 to javafx.fxml;
    exports com.mycompany.atividade9;
}
