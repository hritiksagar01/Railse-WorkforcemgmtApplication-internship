package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.service;


import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.dto.*;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.Priority;

import java.util.List;

public interface TaskManagementService {
    List<TaskManagementDto> createTasks(TaskCreateRequest request);
    List<TaskManagementDto> updateTasks(UpdateTaskRequest request);
    String assignByReference(AssignByReferenceRequest request);
    List<TaskManagementDto> fetchTasksByDate(TaskFetchByDateRequest request);
    TaskManagementDto findTaskById(Long id);

    TaskManagementDto updateTaskPriority(Long id, Priority priority);

    List<TaskManagementDto> getTasksByPriority(Priority priority);
}

