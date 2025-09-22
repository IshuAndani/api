//package com.ishu.api;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.web.client.RestTemplate;
//import org.springframework.http.*;
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//@SpringBootApplication
//public class BajajTestApplication implements CommandLineRunner {
//
//    public static void main(String[] args) {
//        SpringApplication.run(BajajTestApplication.class, args);
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        RestTemplate restTemplate = new RestTemplate();
//        ObjectMapper mapper = new ObjectMapper();
//
//        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
//        String requestJson = """
//                {
//                  "name": "John Doe",
//                  "regNo": "REG12347",
//                  "email": "john@example.com"
//                }
//                """;
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//
//        HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);
//        ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);
//
//        JsonNode jsonResponse = mapper.readTree(response.getBody());
//        String webhookUrl = jsonResponse.get("webhook").asText();
//        String accessToken = jsonResponse.get("accessToken").asText();
//
//        System.out.println("Webhook: " + webhookUrl);
//        System.out.println("Token: " + accessToken);
//
//        String finalQuery = "SELECT\n" +
//                "    p.AMOUNT AS SALARY,\n" +
//                "    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME,\n" +
//                "    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE,\n" +
//                "    d.DEPARTMENT_NAME\n" +
//                "FROM\n" +
//                "    PAYMENTS p\n" +
//                "JOIN\n" +
//                "    EMPLOYEE e ON p.EMP_ID = e.EMP_ID\n" +
//                "JOIN\n" +
//                "    DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID\n" +
//                "WHERE\n" +
//                "    DAY(p.PAYMENT_TIME) != 1\n" +
//                "ORDER BY\n" +
//                "    p.AMOUNT DESC\n" +
//                "LIMIT 1;";
//
//        headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.set("Authorization", accessToken);
//
//        String escapedQuery = mapper.writeValueAsString(finalQuery);
//
//        String solutionJson = """
//                {
//                  "finalQuery": %s
//                }
//                """.formatted(eascapedQuery);
//
//        entity = new HttpEntity<>(solutionJson, headers);
//        ResponseEntity<String> submitResponse = restTemplate.postForEntity(webhookUrl, entity, String.class);
//
//        System.out.println("Submit Response: " + submitResponse.getBody());
//    }
//}
