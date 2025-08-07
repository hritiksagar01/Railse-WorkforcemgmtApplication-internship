package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.repository;




import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.ReferenceType;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model.TaskManagement;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Optional<TaskManagement> findById(Long id);
    TaskManagement save(TaskManagement task);
    List<TaskManagement> findAll();
    List<TaskManagement> findByReferenceIdAndReferenceType(Long referenceId, ReferenceType referenceType);
    List<TaskManagement> findByAssigneeIdIn(List<Long> assigneeIds);
}
