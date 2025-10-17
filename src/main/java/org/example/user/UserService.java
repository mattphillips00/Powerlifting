package org.example.user;

import jakarta.transaction.Transactional;
import org.example.exercise.ExerciseType;
import org.example.records.PersonalRecord;
import org.example.records.PersonalRecordEntry;
import org.example.records.PersonalRecordRepository;
import org.example.records.RecordType;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PersonalRecordRepository recordRepo;

    public UserService(UserRepository userRepository, PersonalRecordRepository recordRepo) {
        this.userRepository = userRepository;
        this.recordRepo = recordRepo;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    @Transactional
    public User addPersonalRecord(Long userId, PersonalRecordDto dto) {
        var user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        var pr = new PersonalRecord(dto.exerciseType(), dto.recordType());

        if (dto.history() != null) {
            for (var entryDto : dto.history()) {
                var entry = new PersonalRecordEntry(entryDto.value(), entryDto.reps(), entryDto.date());
                entry.setPersonalRecord(pr);
                pr.getHistory().add(entry);
            }
        }

        user.addPersonalRecord(pr);
        return userRepository.save(user);
    }

    @Transactional
    public PersonalRecord addEntryToRecord(Long recordId, double value, int reps, LocalDate date) {
        var record = recordRepo.findById(recordId)
            .orElseThrow(() -> new IllegalArgumentException("Record not found: " + recordId));

        var entry = new PersonalRecordEntry(value, reps, date);
        entry.setPersonalRecord(record);
        record.getHistory().add(entry);

        return recordRepo.save(record);
    }

    @Transactional
    public User addOrUpdatePersonalRecord(Long userId, PersonalRecordDto dto) {
        final var user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        final var existingRecord = user.getPersonalRecords().stream()
            .filter(pr -> pr.getExerciseType() == dto.exerciseType() && pr.getRecordType() == dto.recordType())
            .findFirst()
            .orElse(null);

        PersonalRecord pr;
        if (existingRecord != null) {
            pr = existingRecord;
        } else {
            pr = new PersonalRecord(dto.exerciseType(), dto.recordType());
            user.addPersonalRecord(pr);
        }

        if (dto.history() != null) {
            for (var entryDto : dto.history()) {
                final var entry = new PersonalRecordEntry(entryDto.value(), entryDto.reps(), entryDto.date());
                entry.setPersonalRecord(pr);
                pr.getHistory().add(entry);
            }
        }

        return userRepository.save(user);
    }

    public record PersonalRecordDto(ExerciseType exerciseType, RecordType recordType, List<PersonalRecordEntryDto> history) {}
    public record PersonalRecordEntryDto(double value, int reps, LocalDate date) {}
}

