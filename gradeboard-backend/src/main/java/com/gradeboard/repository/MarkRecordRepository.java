package com.gradeboard.repository;
import com.gradeboard.model.MarkRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarkRecordRepository extends JpaRepository<MarkRecord, Long> {
    // findAll(), findById(), save(), deleteById() all come free
}