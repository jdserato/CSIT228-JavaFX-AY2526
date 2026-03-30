package com.codechum.csit228g12fx;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CalculatorController {
    public TextField tfResult;
    private int stored = 0;
    private boolean lastIsOp = false;

    public void onBtnNumberClick(ActionEvent event) {
        Button btn = (Button) event.getSource();
        if (tfResult.getText().equals("0") || lastIsOp) {
            tfResult.setText(btn.getText());
        } else {
            tfResult.appendText(btn.getText());
        }
        lastIsOp = false;
    }

    public void onBtnOpClicked(ActionEvent event) {
        if (lastIsOp) {
            return;
        }
        char op = ((Button) event.getSource()).getText().charAt(0);
        int current = Integer.parseInt(tfResult.getText());

        lastIsOp = true;
        switch (op) {
            case '+':
                stored = current + stored;
                break;
            case '/':
                stored = stored / current;
                break;
            case '-':
                stored = stored - current;
                break;
            case '*':
                stored = stored * current;
                break;
        }
        tfResult.setText(String.valueOf(stored));
    }
}
