package com.library.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "issues")
public class Issue {

    @Id
    private String id;

    private String bookId;
    private String studentName;

    private String issueDate;
    private String returnDate;
    private boolean returned;
}