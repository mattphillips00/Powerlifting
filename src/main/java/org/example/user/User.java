package org.example.user;

import jakarta.persistence.*;
import org.example.constants.MeasurementUnit;
import org.example.records.PersonalRecord;
import org.example.training.TrainingPlan;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PersonalRecord> personalRecords = new ArrayList<>();

    private String name;
    private String email;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "performance_log_id")
    private PerformanceLog performanceLog;

    @Enumerated(EnumType.STRING)
    private MeasurementUnit preferredUnitOfMeasurement;

    @ManyToOne
    @JoinColumn(name = "training_plan_id")
    private TrainingPlan currTrainingPlan;

    protected User() {}

    public User(long id, String name, String email, PerformanceLog performanceLog, MeasurementUnit preferredUnitOfMeasurement) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.performanceLog = performanceLog;
        this.preferredUnitOfMeasurement = preferredUnitOfMeasurement;
    }

    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public PerformanceLog getPerformanceLog() {
        return performanceLog;
    }

    public void setPerformanceLog(PerformanceLog performanceLog) {
        this.performanceLog = performanceLog;
    }

    public MeasurementUnit getPreferredUnitOfMeasurement() {
        return preferredUnitOfMeasurement;
    }

    public void setPreferredUnitOfMeasurement(MeasurementUnit preferredUnitOfMeasurement) {
        this.preferredUnitOfMeasurement = preferredUnitOfMeasurement;
    }

    public TrainingPlan getCurrTrainingPlan() {
        return currTrainingPlan;
    }

    public void setCurrTrainingPlan(TrainingPlan currTrainingPlan) {
        this.currTrainingPlan = currTrainingPlan;
    }

    public List<PersonalRecord> getPersonalRecords() {
        return personalRecords;
    }

    public void setPersonalRecords(List<PersonalRecord> personalRecords) {
        this.personalRecords = personalRecords;
    }

    public void addPersonalRecord(PersonalRecord record) {
        record.setUser(this);
        personalRecords.add(record);
    }
}
