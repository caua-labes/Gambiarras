package org.sextafeira.sextafeira.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import org.sextafeira.sextafeira.model.JiraIssueModel;
import org.sextafeira.sextafeira.service.GetDailyIssuesGateway;

import java.net.URL;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import java.util.StringJoiner;

public class GetDailyBoardController implements Initializable {

    @FXML
    private VBox credentialForm;

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField searchField;

    @FXML
    private VBox cardContainer;

    @FXML
    private TextArea dailyChatScript;

    @FXML
    private TextArea dailyScriptIssueNotIn;

    @FXML
    private TextArea dailyScriptIssueIn;

    GetDailyIssuesGateway gateway;

    List<JiraIssueModel> issues;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        gateway = new GetDailyIssuesGateway();
    }

    public void searchIssuesFromJira(){
        var username = usernameField.getCharacters().toString();
        var password = passwordField.getCharacters().toString();
        if (username.isBlank() || password.isBlank()){
            throw new IllegalArgumentException("Os campos não devem ser null");
        }
        var list = gateway.execute(username, password);
        issues = list;
        setIssues(list);
        if (credentialForm != null) {
            credentialForm.setVisible(false);
            credentialForm.setManaged(false);
        }
    }

    public void setIssues(List<JiraIssueModel> issues) {
        cardContainer.getChildren().clear();
        searchField.setText("");
        try {
            for (JiraIssueModel issue : issues) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/sextafeira/sextafeira/jira-issue-card.fxml"));
                VBox card = loader.load();

                JiraIssueCardController cardController = loader.getController();
                cardController.setModel(issue);

                cardContainer.getChildren().add(card);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchIssueByCode() {
        try {
            var code = searchField.getText();
            if (code.isBlank()) {
                setIssues(issues);
                return;
            }
            var codeFormated = "HCMNPC-" + code;
            cardContainer.getChildren().clear();

            var issuesCopy = issues;
            var issue = issuesCopy.stream().filter(issueModel -> issueModel.getKey().equals(codeFormated)).findFirst();

            if (issue.isPresent()){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/sextafeira/sextafeira/jira-issue-card.fxml"));
                VBox card = loader.load();

                JiraIssueCardController cardController = loader.getController();
                cardController.setModel(issue.get());

                cardContainer.getChildren().add(card);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String formatDailyReport() {
        StringBuilder report = new StringBuilder();
        var date = LocalDate.now();

        if (date.getDayOfWeek().equals(DayOfWeek.FRIDAY)){
            date = date.plusDays(2L);
        }

        report.append("To do List - ")
                .append(date.getDayOfMonth())
                .append("/")
                .append(date.getMonthValue())
                .append(System.lineSeparator())
                .append(System.lineSeparator());

        for (Node cardContainer : cardContainer.getChildren()) {
            Parent parent = (Parent) cardContainer;
            Label keyLabel = (Label) parent.lookup("#keyLabel");
            ComboBox dailyStatus = (ComboBox) parent.lookup("#dailyStatus");
            Label sizeOfChanges = (Label) parent.lookup("#sizeOfChanges");
            TextField details = (TextField) parent.lookup("#details");
            if (keyLabel != null && dailyStatus != null) {
                String key = keyLabel.getText();
                String status = dailyStatus.getValue() != null ? dailyStatus.getValue().toString() : "";
                String size = sizeOfChanges != null ? sizeOfChanges.getText() : "";
                String detail = details != null ? details.getText() : "";

                if (!key.isEmpty() && !status.isEmpty()) {
                    StringBuilder line = new StringBuilder();
                    line.append(key).append(" - ").append(status);
                    if (!detail.isEmpty()) {
                        line.append(" - ").append(detail);
                    }
                    if (!size.isEmpty() && !size.equals("0")) {
                        line.append("(").append(size).append(")");
                    }

                    report.append(line).append("\n");
                }
            }
        }

        return report.toString().trim();
    }

    private String formatIssueInScript() {
        StringBuilder report = new StringBuilder();
        report.append("issue in (");
        StringJoiner joiner = new StringJoiner(",\n");
        for (Node cardContainer : cardContainer.getChildren()) {
            Parent parent = (Parent) cardContainer;
            Label keyLabel = (Label) parent.lookup("#keyLabel");
            if (keyLabel != null) {
                joiner.add(keyLabel.getText());
            }
        }
        report.append(joiner.toString());
        report.append(") ORDER BY updatedDate asc");
        return report.toString();
    }

    private String formatIssueNotInScript() {
        StringBuilder report = new StringBuilder();
        report.append("issue NOT in (");
        StringJoiner joiner = new StringJoiner(",\n");
        for (Node cardContainer : cardContainer.getChildren()) {
            Parent parent = (Parent) cardContainer;
            Label keyLabel = (Label) parent.lookup("#keyLabel");
            if (keyLabel != null) {
                joiner.add(keyLabel.getText());
            }
        }
        report.append(joiner.toString());
        report.append(") AND status NOT IN (Done, Closed, \"To Do\", Backlog) ORDER BY updatedDate asc");
        return report.toString();
    }

    public void generateScript(){
        dailyChatScript.setText(formatDailyReport());
        dailyScriptIssueIn.setText(formatIssueInScript());
        dailyScriptIssueNotIn.setText(formatIssueNotInScript());
    }
}
