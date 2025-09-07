package com.example.Health.Worker.Management.Worker.Database;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class FieldVisitRepo {

    @Id
    @GeneratedValue(strategy =  GenerationType.AUTO)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public HealthWorker getWorker() {
        return worker;
    }

    public void setWorker(HealthWorker worker) {
        this.worker = worker;
    }

    public HealthFacility getFacility() {
        return facility;
    }

    public void setFacility(HealthFacility facility) {
        this.facility = facility;
    }

    public LocalDateTime getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDateTime visitDate) {
        this.visitDate = visitDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @ManyToOne
    private HealthWorker worker;

    @ManyToOne
    private HealthFacility facility;

    private LocalDateTime visitDate;
    private String notes;
}
