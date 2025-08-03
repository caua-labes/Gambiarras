package org.sextafeira.sextafeira.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.sextafeira.sextafeira.model.JiraIssueModel;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class GetDailyIssuesGateway {

    private final String url = "https://jira.senior.com.br/rest/greenhopper/1.0/xboard/work/allData.json?rapidViewId=20826&selectedProjectKey=HCMNPC&activeQuickFilters=36869&_=1753989665974";

    ObjectMapper objectMapper;

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(30))
            .build();

    public List<JiraIssueModel> execute(String username, String password) {
        return List.of(
                new JiraIssueModel("HCMNPC-7631", "[VALIDAÇÃO DO FLUXO] - Validação do fluxo completo da estória", "Natan Cavasin", "In Progress", false),
                new JiraIssueModel("HCMNPC-7422", "[EXECUÇÃO DE TESTES] Executar testes manuais", "Jalmir Winter", "Blocked", false),
                new JiraIssueModel("HCMNPC-7776", "[FRONTEND] - Ajustes de layout", "Vinicius Kock", "In Progress", false)
        );
        /*String auth = username + ":" + password;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Authorization", "Basic " + encodedAuth)
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .GET()
                    .timeout(Duration.ofSeconds(30))
                    .build();

            var response = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString());

            JsonNode rootNode = objectMapper.readTree(response.body());
            JsonNode issuesNode = rootNode.path("issuesData").path("issues");

            List<JiraIssueModel> issues = new ArrayList<>();

            if (issuesNode.isArray()) {
                for (JsonNode issueNode : issuesNode) {
                    JiraIssueModel issue = new JiraIssueModel();

                    issue.setKey(issueNode.path("key").asText());
                    issue.setSummary(issueNode.path("summary").asText());
                    issue.setAssigneeName(issueNode.path("assigneeName").asText());
                    issue.setStatusName(issueNode.path("statusName").asText());
                    issue.setHidden(issueNode.path("hidden").asBoolean());

                    issues.add(issue);
                }
            }
            return issues;
        } catch (IOException | InterruptedException ex){
            throw new IllegalArgumentException("Error calling jira board", ex);
        }*/
    }
}
