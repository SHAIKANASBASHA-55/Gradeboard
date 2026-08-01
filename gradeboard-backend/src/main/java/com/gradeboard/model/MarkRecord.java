package com.gradeboard.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mark_record")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MarkRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(name = "student_name", nullable = false)
    private String studentName;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = true) // null = absent, same convention as before
    private Integer marks;

    public boolean isAbsent() { return marks == null; }
}