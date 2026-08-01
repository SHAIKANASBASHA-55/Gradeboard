// dto/RecordRequest.java  (used for POST/PUT request bodies)
package com.gradeboard.dto;
import lombok.*;

@Getter @Setter
public class RecordRequest {
    private String studentId;
    private String studentName;
    private String subject;
    private Integer marks;
}