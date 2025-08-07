package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model;

import lombok.Data;

@Data
public class TaskCommentRequest {
    private String user;
    private String comment;
}