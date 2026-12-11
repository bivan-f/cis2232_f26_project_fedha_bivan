package ca.hccis.files;

import org.springframework.web.client.RestTemplate;

public class ApiClient {

    public static void main(String[] args) {

        RestTemplate restTemplate =
                new RestTemplate();

        String result =
                restTemplate.getForObject(
                        "http://localhost:8081/api/pokemon",
                        String.class);

        System.out.println(result);
    }
}