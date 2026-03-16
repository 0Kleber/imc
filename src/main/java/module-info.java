module com.example.imc {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.imc to javafx.fxml;
    exports com.example.imc;
    exports com.example.imc.utils;
    opens com.example.imc.utils to javafx.fxml;
  //  exports com.example.imc.view;
  //  opens com.example.imc.view to javafx.fxml;
 //   exports com.example.imc.controller;
  //  opens com.example.imc.controller to javafx.fxml;
    exports com.example.imc.model;
    opens com.example.imc.model to javafx.fxml;
}