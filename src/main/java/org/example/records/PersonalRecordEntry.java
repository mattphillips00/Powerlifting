package org.example.records;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "personal_record_entries")
public class PersonalRecordEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double value;
    private int reps;
    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personal_record_id")
    @JsonBackReference
    private PersonalRecord personalRecord;

    public PersonalRecordEntry() {}

    public PersonalRecordEntry(double value, int reps, LocalDate date) {
        this.value = value;
        this.reps = reps;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public double getValue() {
        return value;
    }

    public int getReps() {
        return reps;
    }

    public LocalDate getDate() {
        return date;
    }

    public PersonalRecord getPersonalRecord() { return personalRecord; }

    public void setValue(double value) {
        this.value = value;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setPersonalRecord(PersonalRecord personalRecord) {
        this.personalRecord = personalRecord;
    }
}



