package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TaskActivity {
    private Long id;
    private Long taskId;
    private String description;
    private String actor;
    private Long timestamp;
}

