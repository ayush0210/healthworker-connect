package com.example.Health.Worker.Management.Worker.Services;

import com.example.Health.Worker.Management.Worker.Database.HealthWorker;
import com.example.Health.Worker.Management.Worker.Repositories.HealthWorkerJPA;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkerService {

    private final HealthWorkerJPA repo;

    public WorkerService(HealthWorkerJPA repo) {
        this.repo = repo;
    }

    public HealthWorker registerWorker(HealthWorker worker) {
        return repo.save(worker);
    }

    public List<HealthWorker> findByRegion(String region){
        return repo.findByRegion(region);
    }
}

