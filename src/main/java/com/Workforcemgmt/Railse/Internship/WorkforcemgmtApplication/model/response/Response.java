package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model.response;

import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.common.exception.StatusCode;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class Response<T> {
    private T data;                  // Actual response data (like task info)
    private Pagination pagination;  // Optional - for paginated results
    private ResponseStatus status;  // Status code and message

    public Response(T data) {
        this(data, null, new ResponseStatus(StatusCode.SUCCESS.getCode(), StatusCode.SUCCESS.getMessage()));
    }

    public Response(T data, Pagination pagination, ResponseStatus status) {
        this.data = data;
        this.pagination = pagination;
        this.status = status;
    }

}
