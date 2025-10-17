package org.example.records;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.example.exercise.ExerciseType;
import org.example.user.User;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static jakarta.persistence.CascadeType.ALL;
import static jakarta.persistence.EnumType.STRING;
import static java.util.Comparator.comparingDouble;

@Entity
@Table(name = "personal_records", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "exercise_type", "record_type"}))
public class PersonalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(STRING)
    protected ExerciseType exerciseType;

    @Enumerated(STRING)
    protected RecordType recordType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "personalRecord", cascade = ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<PersonalRecordEntry> history = new ArrayList<>();

    protected PersonalRecord() {}

    public PersonalRecord(ExerciseType exerciseType, RecordType recordType) {
        this.exerciseType = exerciseType;
        this.recordType = recordType;
    }

    public Long getId() {
        return id;
    }

    public ExerciseType getExerciseType() {
        return exerciseType;
    }

    public RecordType getRecordType() {
        return recordType;
    }

    public List<PersonalRecordEntry> getHistory() {
        return history;
    }

    public void setHistory(List<PersonalRecordEntry> history) {
        this.history = history;
    }

    public void addHistory(PersonalRecordEntry entry) {
        history.add(entry);
    }

    public User getUser() {
        return user;
    }

    public PersonalRecordEntry getCurrentRecord() {
        if (history.isEmpty()) return null;

        Comparator<PersonalRecordEntry> comparator = switch (recordType) {
            case ONE_REP_MAX, VOLUME -> comparingDouble(PersonalRecordEntry::getValue);
            case WEIGHT -> comparingDouble(PersonalRecordEntry::getValue).thenComparingInt(PersonalRecordEntry::getReps);
        };

        return history.stream().max(comparator).orElse(null);
    }

    public void setUser(User user) {
        this.user = user;
    }
}
