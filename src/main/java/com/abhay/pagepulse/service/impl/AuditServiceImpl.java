package com.abhay.pagepulse.service.impl;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDateTime;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import com.abhay.pagepulse.dto.AuditResponse;
import com.abhay.pagepulse.service.AuditService;

@Service
public class AuditServiceImpl implements AuditService {

    @Override
    public AuditResponse audit(String url) {

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .followRedirects(Redirect.ALWAYS)
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .header("User-Agent", "Mozilla/5.0")
                .GET()
                .build();

        try {

            long start = System.currentTimeMillis();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            long end = System.currentTimeMillis();

            Document document = Jsoup.parse(response.body());

            String title = document.title();

            long contentLength = response.body().length();

            return new AuditResponse(
                    url,
                    response.statusCode(),
                    title,
                    end - start,
                    contentLength,
                    LocalDateTime.now().toString());

        } catch (java.net.ConnectException e) {
            throw new RuntimeException("Unable to connect to the website.");
        }
        catch (java.net.http.HttpTimeoutException e) {
            throw new RuntimeException("Request timed out.");
        }
        catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid URL.");
        }
        catch (Exception e) {
            throw new RuntimeException("Unable to audit URL.");
        }
    }
}