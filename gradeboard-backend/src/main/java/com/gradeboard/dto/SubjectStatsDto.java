// dto/SubjectStatsDto.java
package com.gradeboard.dto;
import com.gradeboard.model.MarkRecord;
import lombok.*;
import java.util.List;

@Getter @AllArgsConstructor
public class SubjectStatsDto {
    private String subject;
    private double average;
    private int highest;
    private int lowest;
    private int absentCount;
    private List<MarkRecord> toppers;
}