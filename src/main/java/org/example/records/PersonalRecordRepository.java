package org.example.records;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalRecordRepository extends JpaRepository<PersonalRecord, Long> {}

