package com.example.Health.Worker.Management.Worker.Repositories;

import com.example.Health.Worker.Management.Worker.Database.FieldVisitRepo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FieldVisitJPA extends JpaRepository<FieldVisitRepo, Long> {

    List<FieldVisitRepo> findTop5ByOrderByVisitDateDesc();
}

