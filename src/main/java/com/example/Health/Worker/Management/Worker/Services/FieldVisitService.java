package com.example.Health.Worker.Management.Worker.Services;

import com.example.Health.Worker.Management.Worker.Database.FieldVisitRepo;
import com.example.Health.Worker.Management.Worker.Repositories.FieldVisitJPA;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FieldVisitService {
    private final FieldVisitJPA repofacility;

    public FieldVisitService(FieldVisitJPA repofacility) {
        this.repofacility = repofacility;
    }

    public FieldVisitRepo insert(FieldVisitRepo F){
        return repofacility.save(F);
    }
    public List<FieldVisitRepo> getTop5(){
        return repofacility.findTop5ByOrderByVisitDateDesc();
    }
}
