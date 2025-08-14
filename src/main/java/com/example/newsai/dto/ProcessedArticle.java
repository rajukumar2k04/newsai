package com.example.newsai.dto;

public class ProcessedArticle {
    private String title;
    private String summary;
    private String bias;
    private String source;

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getBias() { return bias; }
    public void setBias(String bias) { this.bias = bias; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}