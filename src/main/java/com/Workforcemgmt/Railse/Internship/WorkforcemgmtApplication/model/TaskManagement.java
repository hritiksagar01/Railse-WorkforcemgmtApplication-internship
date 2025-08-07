package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model;

import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.Priority;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.ReferenceType;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.Task;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.TaskStatus;
import lombok.Data;

@Data
public class TaskManagement {
    private Long id;
    private Long referenceId;
    private ReferenceType referenceType;
    private Task task;
    private String description;
    private TaskStatus status;
    private Long assigneeId; // Simplified from Entity for this assignment
    private Long taskDeadlineTime;
    private Priority priority;
}
