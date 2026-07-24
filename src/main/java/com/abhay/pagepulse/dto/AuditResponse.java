package com.abhay.pagepulse.dto;

public class AuditResponse {

    private String url;
    private int statusCode;
    private String title;
    private long responseTime;
    private long contentLength;
    private String timestamp;

    public AuditResponse() {
    }

    public AuditResponse(String url, int statusCode, String title,
                         long responseTime, long contentLength,
                         String timestamp) {

        this.url = url;
        this.statusCode = statusCode;
        this.title = title;
        this.responseTime = responseTime;
        this.contentLength = contentLength;
        this.timestamp = timestamp;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public long getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(long responseTime) {
        this.responseTime = responseTime;
    }

    public long getContentLength() {
        return contentLength;
    }

    public void setContentLength(long contentLength) {
        this.contentLength = contentLength;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}