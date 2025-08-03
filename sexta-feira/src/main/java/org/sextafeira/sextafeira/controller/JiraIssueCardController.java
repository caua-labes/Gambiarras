package org.sextafeira.sextafeira.controller;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import org.sextafeira.sextafeira.model.JiraIssueModel;

public class JiraIssueCardController {
    @FXML private Label keyLabel;
    @FXML private Label summaryLabel;
    @FXML private Label assigneeLabel;
    @FXML private Label statusLabel;
    @FXML private ComboBox dailyStatus;
    @FXML private Label sizeOfChanges;

    private JiraIssueModel model;

    public void setModel(JiraIssueModel model) {
        this.model = model;
        updateUI();
    }

    private void updateUI() {
        keyLabel.setText(model.getKey());
        summaryLabel.setText(model.getSummary());
        assigneeLabel.setText((model.getAssigneeName() != null ? model.getAssigneeName() : "Unassigned"));
        statusLabel.setText(model.getStatusName());
        sizeOfChanges.setText("0");
    }

    public void lessOne(){
        if ("0".equals(sizeOfChanges.getText())){
            throw new IllegalArgumentException("Não é possivel definir uma quantidade de tentativas negativas ");
        }
        sizeOfChanges.setText(String.valueOf(Long.parseLong(sizeOfChanges.getText()) - 1));
    }

    public void plusOne(){
        sizeOfChanges.setText(String.valueOf(Long.parseLong(sizeOfChanges.getText()) + 1));
    }
}
