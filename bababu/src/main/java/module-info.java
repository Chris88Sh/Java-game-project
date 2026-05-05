module org.example.bababu {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.bababu to javafx.fxml;
    exports org.example.bababu;
}