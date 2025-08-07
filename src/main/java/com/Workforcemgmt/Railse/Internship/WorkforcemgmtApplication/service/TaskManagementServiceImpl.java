package com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.service;


import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.common.exception.ResourceNotFoundException;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.dto.*;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.Priority;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.Task;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.enums.TaskStatus;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.mapper.ITaskManagementMapper;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.model.TaskManagement;
import com.Workforcemgmt.Railse.Internship.WorkforcemgmtApplication.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskManagementServiceImpl implements TaskManagementService {

    private final TaskRepository taskRepository;
    private final ITaskManagementMapper taskMapper;

    public TaskManagementServiceImpl(TaskRepository taskRepository, ITaskManagementMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskManagementDto findTaskById(Long id) {
        TaskManagement task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
        return taskMapper.modelToDto(task);
    }

    @Override

    public TaskManagementDto updateTaskPriority(Long taskId, Priority priority) {
        TaskManagement task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));

        task.setPriority(priority);
        TaskManagement updated = taskRepository.save(task);

        return taskMapper.modelToDto(updated);
    }

    @Override
    public List<TaskManagementDto> getTasksByPriority(Priority priority) {

            List<TaskManagement> tasks = taskRepository.findAll().stream()
                    .filter(task -> task.getPriority() == priority)
                    .collect(Collectors.toList());

            return taskMapper.modelListToDtoList(tasks);
        }



    @Override
    public List<TaskManagementDto> createTasks(TaskCreateRequest createRequest) {
        List<TaskManagement> createdTasks = new ArrayList<>();
        for (TaskCreateRequest.RequestItem item : createRequest.getRequests()) {
            TaskManagement newTask = new TaskManagement();
            newTask.setReferenceId(item.getReferenceId());
            newTask.setReferenceType(item.getReferenceType());
            newTask.setTask(item.getTask());
            newTask.setAssigneeId(item.getAssigneeId());
            newTask.setPriority(item.getPriority());
            newTask.setTaskDeadlineTime(item.getTaskDeadlineTime());
            newTask.setStatus(TaskStatus.ASSIGNED);
            newTask.setDescription("New task created.");
            createdTasks.add(taskRepository.save(newTask));
        }
        return taskMapper.modelListToDtoList(createdTasks);
    }

    @Override
    public List<TaskManagementDto> updateTasks(UpdateTaskRequest updateRequest) {
        List<TaskManagement> updatedTasks = new ArrayList<>();
        for (UpdateTaskRequest.RequestItem item : updateRequest.getRequests()) {
            TaskManagement task = taskRepository.findById(item.getTaskId())
                    .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + item.getTaskId()));

            if (item.getTaskStatus() != null) {
                task.setStatus(item.getTaskStatus());
            }
            if (item.getDescription() != null) {
                task.setDescription(item.getDescription());
            }
            updatedTasks.add(taskRepository.save(task));
        }
        return taskMapper.modelListToDtoList(updatedTasks);
    }


    @Override
    public String assignByReference(AssignByReferenceRequest request) {
        List<Task> applicableTasks = Task.getTasksByReferenceType(request.getReferenceType());
        List<TaskManagement> existingTasks = taskRepository.findByReferenceIdAndReferenceType(request.getReferenceId(), request.getReferenceType());
        for (Task taskType : applicableTasks) {

            List<TaskManagement> tasksOfType = existingTasks.stream()
                    .filter(t -> t.getTask() == taskType && t.getStatus() != TaskStatus.COMPLETED)
                    .collect(Collectors.toList());


            if (!tasksOfType.isEmpty()) {
                TaskManagement toAssign = tasksOfType.get(0);
                toAssign.setAssigneeId(request.getAssigneeId());
                toAssign.setStatus(TaskStatus.ASSIGNED);
                taskRepository.save(toAssign);

                for (int i = 1; i < tasksOfType.size(); i++) {
                    TaskManagement toCancel = tasksOfType.get(i);
                    toCancel.setStatus(TaskStatus.CANCELLED);
                    taskRepository.save(toCancel);
                }
            }

            else {
                TaskManagement newTask = new TaskManagement();
                newTask.setReferenceId(request.getReferenceId());
                newTask.setReferenceType(request.getReferenceType());
                newTask.setTask(taskType);
                newTask.setAssigneeId(request.getAssigneeId());
                    newTask.setStatus(TaskStatus.ASSIGNED);
                taskRepository.save(newTask);
            }
        }

        return "Tasks assigned successfully for reference " + request.getReferenceId();
    }

    @Override
    public List<TaskManagementDto> fetchTasksByDate(TaskFetchByDateRequest request) {
        List<TaskManagement> tasks = taskRepository.findByAssigneeIdIn(request.getAssigneeIds());



        List<TaskManagement> filteredTasks = tasks.stream()
                .filter(task ->
                        task.getStatus() != TaskStatus.CANCELLED &&
                                task.getTaskDeadlineTime() != null &&
                                task.getTaskDeadlineTime() >= request.getStartDate() &&
                                task.getTaskDeadlineTime() <= request.getEndDate()
                )
                .collect(Collectors.toList());


        return taskMapper.modelListToDtoList(filteredTasks);
    }
}

