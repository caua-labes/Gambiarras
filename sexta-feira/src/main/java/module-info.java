module org.sextafeira.sextafeira {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;


    opens org.sextafeira.sextafeira.controller to javafx.fxml;
    exports org.sextafeira.sextafeira;
}