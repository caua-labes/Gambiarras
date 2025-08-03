package org.sextafeira.sextafeira.model;

public class JiraIssueModel {
    String key;
    String summary;
    String assigneeName;
    String statusName;
    boolean hidden;

    public JiraIssueModel(String key, String summary, String assigneeName, String statusName, boolean hidden) {
        this.key = key;
        this.summary = summary;
        this.assigneeName = assigneeName;
        this.statusName = statusName;
        this.hidden = hidden;
    }

    public JiraIssueModel() {
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getAssigneeName() {
        return assigneeName;
    }

    public void setAssigneeName(String assigneeName) {
        this.assigneeName = assigneeName;
    }

    public String getStatusName() {
        return statusName;
    }

    public void setStatusName(String statusName) {
        this.statusName = statusName;
    }

    public boolean isHidden() {
        return hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }
}
