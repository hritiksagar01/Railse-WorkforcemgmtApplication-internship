package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.mapper;
// FILE: src/main/java/com/railse/hiring/workforcemgmt/mapper/ITaskManagementMapper.java

import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.dto.TaskManagementDto;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model.TaskManagement;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ITaskManagementMapper {
    ITaskManagementMapper INSTANCE = Mappers.getMapper(ITaskManagementMapper.class);

    TaskManagementDto modelToDto(TaskManagement model);

    TaskManagement dtoToModel(TaskManagementDto dto);

    List<TaskManagementDto> modelListToDtoList(List<TaskManagement> models);

}
