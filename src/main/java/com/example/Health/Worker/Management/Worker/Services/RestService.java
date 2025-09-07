package com.example.Health.Worker.Management.Worker.Services;

import com.example.Health.Worker.Management.Worker.apiExceptions.ExternalApiException;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RestService {

    public final RestTemplate restTemplate = new RestTemplate();

    public String fetchFacilities() {
        String url = "https://disease.sh/v3/covid-19/countries/India";
        try {
            return restTemplate.getForObject(url, String.class);
        }
        catch (Exception e){
            throw new  ExternalApiException("Failed to fetch data");
        }
    }
}
