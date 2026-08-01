package com.gradeboard.service;

import com.gradeboard.model.MarkRecord;
import com.gradeboard.repository.MarkRecordRepository;
import com.gradeboard.dto.SubjectStatsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class GradeAggregatorService {

    @Autowired
    private MarkRecordRepository repository;

    public List<MarkRecord> getAllRecords() { return repository.findAll(); }

    public MarkRecord addRecord(String studentId, String studentName, String subject, Integer marks) {
        MarkRecord r = new MarkRecord(null, studentId.trim(), studentName.trim(),
                normalizeSubject(subject), marks);
        return repository.save(r);
    }

    public boolean updateRecord(Long id, String studentId, String studentName, String subject, Integer marks) {
        return repository.findById(id).map(r -> {
            r.setStudentId(studentId.trim());
            r.setStudentName(studentName.trim());
            r.setSubject(normalizeSubject(subject));
            r.setMarks(marks);
            repository.save(r);
            return true;
        }).orElse(false);
    }

    public boolean deleteRecord(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    private String normalizeSubject(String subject) {
        String t = subject.trim().toLowerCase();
        return t.isEmpty() ? t : Character.toUpperCase(t.charAt(0)) + t.substring(1);
    }

    public Map<String, List<MarkRecord>> buildSubjectMap() {
        Map<String, List<MarkRecord>> map = new LinkedHashMap<>();
        for (MarkRecord r : repository.findAll())
            map.computeIfAbsent(r.getSubject(), k -> new ArrayList<>()).add(r);
        return map;
    }

    public Map<String, List<MarkRecord>> buildStudentMap() {
        Map<String, List<MarkRecord>> map = new LinkedHashMap<>();
        for (MarkRecord r : repository.findAll())
            map.computeIfAbsent(r.getStudentId(), k -> new ArrayList<>()).add(r);
        return map;
    }

    public double getOverallAverage(List<MarkRecord> recs) {
        int sum = 0, count = 0;
        for (MarkRecord r : recs) if (!r.isAbsent()) { sum += r.getMarks(); count++; }
        return count == 0 ? 0.0 : (double) sum / count;
    }

    public SubjectStatsDto getSubjectStats(String subject, List<MarkRecord> recs) {
        List<MarkRecord> present = recs.stream().filter(r -> !r.isAbsent()).toList();
        int absentCount = recs.size() - present.size();
        if (present.isEmpty())
            return new SubjectStatsDto(subject, 0.0, 0, 0, absentCount, List.of());

        int sum = 0, max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for (MarkRecord r : present) {
            sum += r.getMarks();
            max = Math.max(max, r.getMarks());
            min = Math.min(min, r.getMarks());
        }
        List<MarkRecord> toppers = present.stream().filter(r -> r.getMarks() == max).toList();
        return new SubjectStatsDto(subject, (double) sum / present.size(), max, min, absentCount, toppers);
    }

    public List<SubjectStatsDto> getAllSubjectStats() {
        List<SubjectStatsDto> out = new ArrayList<>();
        buildSubjectMap().forEach((subj, recs) -> out.add(getSubjectStats(subj, recs)));
        return out;
    }
}