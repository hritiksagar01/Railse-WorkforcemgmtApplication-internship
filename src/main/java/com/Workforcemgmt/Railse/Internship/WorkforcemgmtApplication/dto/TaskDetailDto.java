package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.dto;

import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model.TaskActivity;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model.TaskComment;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

import java.util.List;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class TaskDetailDto {
    private TaskManagementDto task;
    private List<TaskActivity> activityHistory;
    private List<TaskComment> comments;
}

