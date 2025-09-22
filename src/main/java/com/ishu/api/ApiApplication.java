package com.ishu.api;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootApplication
public class ApiApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(ApiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();
        ObjectMapper mapper = new ObjectMapper();

        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
        String requestJson = """
                {
                  "name": "Ishu Andani",
                  "regNo": "0101CS221061",
                  "email": "ishuandani21@gmail.com"
                }
                """;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);
        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

        // Get and print the status code of the first API call
        int statusCode1 = response.getStatusCode().value();
        System.out.println("Webhook Generation Status Code: " + statusCode1);

        JsonNode jsonResponse = mapper.readTree(response.getBody());
        String webhookUrl = jsonResponse.get("webhook").asText();
        String accessToken = jsonResponse.get("accessToken").asText();

        System.out.println("Webhook: " + webhookUrl);
        System.out.println("Token: " + accessToken);

        String finalQuery = "SELECT\n" +
                "    p.AMOUNT AS SALARY,\n" +
                "    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,\n" +
                "    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,\n" +
                "    d.DEPARTMENT_NAME\n" +
                "FROM\n" +
                "    PAYMENTS p\n" +
                "JOIN\n" +
                "    EMPLOYEE e ON p.EMP_ID = e.EMP_ID\n" +
                "JOIN\n" +
                "    DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID\n" +
                "WHERE\n" +
                "    DAY(p.PAYMENT_TIME) != 1\n" +
                "ORDER BY\n" +
                "    p.AMOUNT DESC\n" +
                "LIMIT 1;";

        headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken);

        String escapedQuery = mapper.writeValueAsString(finalQuery);

        String solutionJson = """
                {
                  "finalQuery": %s
                }
                """.formatted(escapedQuery);

        entity = new HttpEntity<>(solutionJson, headers);
        ResponseEntity<String> submitResponse = restTemplate.postForEntity(webhookUrl, entity, String.class);

        // Get and print the status code of the second API call
        int statusCode2 = submitResponse.getStatusCode().value();
        System.out.println("Query Submission Status Code: " + statusCode2);

        System.out.println("Submit Response: " + submitResponse.getBody());
    }
}