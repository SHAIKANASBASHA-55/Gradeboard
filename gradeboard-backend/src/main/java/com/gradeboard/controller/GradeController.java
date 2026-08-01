package com.gradeboard.controller;

import com.gradeboard.dto.RecordRequest;
import com.gradeboard.model.MarkRecord;
import com.gradeboard.service.GradeAggregatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // React dev server
public class GradeController {

    @Autowired
    private GradeAggregatorService service;

    @GetMapping("/overview")
    public Map<String, Object> overview() {
        List<MarkRecord> all = service.getAllRecords();
        List<MarkRecord> present = all.stream().filter(r -> !r.isAbsent()).toList();
        double classAvg = present.isEmpty() ? 0 :
            present.stream().mapToInt(MarkRecord::getMarks).average().orElse(0);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("totalStudents", service.buildStudentMap().size());
        body.put("totalSubjects", service.buildSubjectMap().size());
        body.put("totalEntries", all.size());
        body.put("classAverage", classAvg);
        body.put("absentCount", all.size() - present.size());
        return body;
    }

    @GetMapping("/records")
    public List<MarkRecord> getRecords() { return service.getAllRecords(); }

    @PostMapping("/records")
    public ResponseEntity<?> addRecord(@RequestBody RecordRequest req) {
        if (req.getStudentId() == null || req.getStudentName() == null || req.getSubject() == null)
            return ResponseEntity.badRequest().body(Map.of("error", "studentId, studentName and subject are required"));
        MarkRecord created = service.addRecord(req.getStudentId(), req.getStudentName(), req.getSubject(), req.getMarks());
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/records/{id}")
    public ResponseEntity<?> updateRecord(@PathVariable Long id, @RequestBody RecordRequest req) {
        boolean ok = service.updateRecord(id, req.getStudentId(), req.getStudentName(), req.getSubject(), req.getMarks());
        return ok ? ResponseEntity.ok(Map.of("updated", true))
                  : ResponseEntity.status(404).body(Map.of("error", "record not found"));
    }

    @DeleteMapping("/records/{id}")
    public ResponseEntity<?> deleteRecord(@PathVariable Long id) {
        boolean ok = service.deleteRecord(id);
        return ok ? ResponseEntity.ok(Map.of("deleted", true))
                  : ResponseEntity.status(404).body(Map.of("error", "record not found"));
    }

    @GetMapping("/subjects")
    public Object subjects() { return service.getAllSubjectStats(); }

    @GetMapping("/students")
    public List<Map<String, Object>> students() {
        List<Map<String, Object>> out = new ArrayList<>();
        service.buildStudentMap().forEach((id, recs) -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("studentId", id);
            m.put("studentName", recs.get(0).getStudentName());
            m.put("overallAverage", service.getOverallAverage(recs));
            m.put("records", recs);
            out.add(m);
        });
        return out;
    }
}