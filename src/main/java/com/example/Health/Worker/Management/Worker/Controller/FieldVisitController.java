package com.example.Health.Worker.Management.Worker.Controller;

import com.example.Health.Worker.Management.Worker.Database.FieldVisitRepo;
import com.example.Health.Worker.Management.Worker.Services.FieldVisitService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visits")
public class FieldVisitController {
    private final FieldVisitService service;

    public FieldVisitController(FieldVisitService service) {
        this.service = service;
    }

    @PostMapping
    public FieldVisitRepo insert(@RequestBody FieldVisitRepo R){
        return service.insert(R);
    }

    @GetMapping("/top5")
    public List<FieldVisitRepo> getTop5(){
        return service.getTop5();
    }
}
