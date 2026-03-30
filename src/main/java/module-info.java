module com.codechum.csit228g12fx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.codechum.csit228g12fx to javafx.fxml;
    exports com.codechum.csit228g12fx;
}