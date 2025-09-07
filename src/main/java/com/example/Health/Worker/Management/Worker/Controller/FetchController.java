package com.example.Health.Worker.Management.Worker.Controller;

import com.example.Health.Worker.Management.Worker.Services.RestService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fetch")
public class FetchController {
    public final RestService restService;

    public FetchController(RestService restService) {
        this.restService = restService;
    }

    @GetMapping("/data")
    public String fetch(){
        return restService.fetchFacilities();
    }
}
