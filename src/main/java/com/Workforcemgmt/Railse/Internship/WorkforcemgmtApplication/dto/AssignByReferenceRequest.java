package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.dto;

import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.ReferenceType;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;

@Data
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class AssignByReferenceRequest {
    private Long referenceId;
    private ReferenceType referenceType;
    private Long assigneeId;
}
