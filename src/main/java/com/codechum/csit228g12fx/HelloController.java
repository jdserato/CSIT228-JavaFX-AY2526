package com.codechum.csit228g12fx;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class HelloController {
    public TextField tfName;
    public RadioButton rbFemale;
    public RadioButton rbMale;
    public ComboBox<String> cbProgram;
    @FXML
    private Label welcomeText;
    private boolean naclick = false;

    public void initialize() {
        cbProgram.getItems().addAll("BSIT", "BSCS", "BSCpE", "BS Nursing");
    }

    @FXML
    protected void onHelloButtonClick() {
        if (!naclick) {
            String s = "Welcome, " + tfName.getText() + " ";
            s += rbFemale.isSelected() ? "Female " : "Male ";
            s += cbProgram.getValue();
            welcomeText.setText(s);
        } else {
            welcomeText.setText("");
        }
        naclick = false;
    }
}
