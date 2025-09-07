package com.example.Health.Worker.Management.Worker.Repositories;

import com.example.Health.Worker.Management.Worker.Database.HealthFacility;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HealthFacilityJPA extends JpaRepository<HealthFacility, Long> {

}
