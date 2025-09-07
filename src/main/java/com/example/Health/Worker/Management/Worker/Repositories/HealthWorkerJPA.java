package com.example.Health.Worker.Management.Worker.Repositories;

import com.example.Health.Worker.Management.Worker.Database.HealthWorker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HealthWorkerJPA extends JpaRepository<HealthWorker, Long> {
    List<HealthWorker> findByRegion(String region);
}

