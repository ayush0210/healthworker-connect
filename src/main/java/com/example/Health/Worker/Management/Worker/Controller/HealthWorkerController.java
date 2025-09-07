package com.example.Health.Worker.Management.Worker.Controller;

import com.example.Health.Worker.Management.Worker.Database.HealthWorker;
import com.example.Health.Worker.Management.Worker.Services.WorkerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/worker")
public class HealthWorkerController {

    private final WorkerService service;

    public HealthWorkerController(WorkerService service){
        this.service= service;
    }

    @PostMapping
    public HealthWorker insert(@RequestBody HealthWorker H){
        return service.registerWorker(H);
    }

    @GetMapping("/region/{region}")
    public List<HealthWorker> getByRegion(@PathVariable String region){
        return service.findByRegion(region);
    }

}
