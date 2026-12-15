package com.markhopkins.agiletracker.issue;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.markhopkins.agiletracker.exception.InvalidEnumValueException;
import com.markhopkins.agiletracker.issue.dto.CreateIssueRequest;
import com.markhopkins.agiletracker.issue.dto.IssueResponse;
import com.markhopkins.agiletracker.issue.dto.UpdateIssuePriorityRequest;
import com.markhopkins.agiletracker.issue.dto.UpdateIssueRequest;
import com.markhopkins.agiletracker.issue.dto.UpdateIssueStatusRequest;
import com.markhopkins.agiletracker.issue.dto.UpdateIssueTypeRequest;
import com.markhopkins.agiletracker.issue.exception.IssueNotFoundException;
import com.markhopkins.agiletracker.project.ProjectRepository;
import com.markhopkins.agiletracker.project.exception.ProjectNotFoundException;
import com.markhopkins.agiletracker.sprint.SprintRepository;
import com.markhopkins.agiletracker.sprint.exception.SprintNotFoundException;
import com.markhopkins.agiletracker.user.UserRepository;
import com.markhopkins.agiletracker.user.exception.UserNotFoundException;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class IssueService {
        private final IssueMapper issueMapper;
        private final IssueRepository issueRepository;
        private final ProjectRepository projectRepository;
        private final UserRepository userRepository;
        private final SprintRepository sprintRepository;

        public IssueResponse getIssueById(Long id) {
                return issueMapper.toIssueResponse(issueRepository.findIssueById(id)
                                .orElseThrow(() -> new IssueNotFoundException(id)));
        }

        public List<IssueResponse> findAllIssues(Long sprintId) {
                if (sprintId != null) {
                        if (!sprintRepository.existsByIdAndIsDeletedFalse(sprintId)) {
                                throw new SprintNotFoundException(sprintId);
                        }
                        return issueRepository.findIssuesBySprintId(sprintId).stream().map(issueMapper::toIssueResponse).toList();
                }
                return issueRepository.findAllActive().stream().map(issueMapper::toIssueResponse).toList();
        }

        public IssueResponse createIssue(CreateIssueRequest request) {
                var project = projectRepository.findProjectById(request.getProjectId())
                                .orElseThrow(() -> new ProjectNotFoundException(request.getProjectId()));
                var reporter = userRepository.findUserById(request.getReporterId())
                                .orElseThrow(() -> new UserNotFoundException(request.getReporterId()));
                var owner = request.getOwnerId() != null
                                ? userRepository.findUserById(request.getOwnerId())
                                                .orElseThrow(() -> new UserNotFoundException(request.getOwnerId()))
                                : null;
                var assignee = request.getAssigneeId() != null
                                ? userRepository.findUserById(request.getAssigneeId())
                                                .orElseThrow(() -> new UserNotFoundException(request.getAssigneeId()))
                                : null;
                var sprint = request.getSprintId() != null
                                ? sprintRepository.findSprintById(request.getSprintId())
                                                .orElseThrow(() -> new SprintNotFoundException(request.getSprintId()))
                                : null;

                IssueStatus issueStatus;
                IssueType issueType;
                IssuePriority issuePriority;
                try {
                        issueStatus = IssueStatus.valueOf(request.getStatus().toUpperCase());
                } catch (IllegalArgumentException e) {
                        throw new InvalidEnumValueException(
                                        "Invalid status. Valid statuses are: " + Arrays.toString(IssueStatus.values()));
                }
                try {
                        issueType = IssueType.valueOf(request.getType().toUpperCase());
                } catch (IllegalArgumentException e) {
                        throw new InvalidEnumValueException(
                                        "Invalid type. Valid types are: " + Arrays.toString(IssueType.values()));
                }
                try {
                        issuePriority = IssuePriority.valueOf(request.getPriority().toUpperCase());
                } catch (IllegalArgumentException e) {
                        throw new InvalidEnumValueException("Invalid priority. Valid priorities are: "
                                        + Arrays.toString(IssuePriority.values()));
                }

                var issue = Issue.builder()
                                .title(request.getTitle())
                                .description(request.getDescription())
                                .issueStatus(issueStatus)
                                .issuePriority(issuePriority)
                                .issueType(issueType)
                                .project(project)
                                .reporter(reporter)
                                .owner(owner)
                                .assignee(assignee)
                                .sprint(sprint)
                                .createdAt(LocalDateTime.now())
                                .updatedAt(LocalDateTime.now())
                                .build();
                return issueMapper.toIssueResponse(issueRepository.save(issue));
        }

        public IssueResponse updateIssue(Long id, UpdateIssueRequest request) {
                var issue = issueRepository.findIssueById(id)
                                .orElseThrow(() -> new IssueNotFoundException(id));
                if (request.getTitle() != null && !request.getTitle().isBlank()) {
                        issue.setTitle(request.getTitle());
                }
                if (request.getDescription() != null) {
                        issue.setDescription(request.getDescription());
                }
                if (request.getProjectId() != null) {
                        var project = projectRepository.findProjectById(request.getProjectId())
                                        .orElseThrow(() -> new ProjectNotFoundException(request.getProjectId()));
                        issue.setProject(project);
                }
                if (request.getReporterId() != null) {
                        var reporter = userRepository.findUserById(request.getReporterId())
                                        .orElseThrow(() -> new UserNotFoundException(request.getReporterId()));
                        issue.setReporter(reporter);
                }
                if (request.getOwnerId() != null) {
                        if (request.getOwnerId() == -1L) {
                                issue.setOwner(null);
                        } else {
                                var owner = userRepository.findUserById(request.getOwnerId())
                                                .orElseThrow(() -> new UserNotFoundException(request.getOwnerId()));
                                issue.setOwner(owner);
                        }
                }
                if (request.getAssigneeId() != null) {
                        if (request.getAssigneeId() == -1L) {
                                issue.setAssignee(null);
                        } else {
                                var assignee = userRepository.findUserById(request.getAssigneeId())
                                                .orElseThrow(() -> new UserNotFoundException(request.getAssigneeId()));
                                issue.setAssignee(assignee);
                        }
                }
                if (request.getSprintId() != null) {
                        if (request.getSprintId() == -1L) {
                                issue.setSprint(null);
                        } else {
                                var sprint = sprintRepository.findSprintById(request.getSprintId())
                                                .orElseThrow(() -> new SprintNotFoundException(request.getSprintId()));
                                issue.setSprint(sprint);
                        }
                }
                issue.setUpdatedAt(LocalDateTime.now());
                return issueMapper.toIssueResponse(issueRepository.save(issue));
        }

        public void deleteIssue(Long id) {
                var issue = issueRepository.findIssueById(id).orElseThrow(() -> new IssueNotFoundException(id));
                // check if allowd to delete check references upwards. I dont think so since i
                // think isdeleted wil lstop this
                issue.setIsDeleted(true);
                issue.setDeletedAt(LocalDateTime.now());
                issueRepository.save(issue);
        }

        public IssueResponse updateIssueStatus(Long id, UpdateIssueStatusRequest request) {
                var issue = issueRepository.findIssueById(id).orElseThrow(() -> new IssueNotFoundException(id));
                try {
                        IssueStatus issueStatus = IssueStatus.valueOf(request.getStatus().toUpperCase());
                        issue.setIssueStatus(issueStatus);
                } catch (IllegalArgumentException e) {
                        throw new InvalidEnumValueException(
                                        "Invalid status. Valid statuses are: " + Arrays.toString(IssueStatus.values()));
                }
                issueRepository.save(issue);
                return issueMapper.toIssueResponse(issue);
        }

        public IssueResponse updateIssueType(Long id, UpdateIssueTypeRequest request) {
                var issue = issueRepository.findIssueById(id).orElseThrow(() -> new IssueNotFoundException(id));
                try {
                        IssueType type = IssueType.valueOf(request.getType().toUpperCase());
                        issue.setIssueType(type);
                } catch (IllegalArgumentException e) {
                        throw new InvalidEnumValueException(
                                        "Invalid type. Valid types are: " + Arrays.toString(IssueType.values()));
                }
                issueRepository.save(issue);
                return issueMapper.toIssueResponse(issue);
        }

        public IssueResponse updateIssuePriority(Long id, UpdateIssuePriorityRequest request) {
                var issue = issueRepository.findIssueById(id).orElseThrow(() -> new IssueNotFoundException(id));
                try {
                        IssuePriority priority = IssuePriority.valueOf(request.getPriority().toUpperCase());
                        issue.setIssuePriority(priority);
                } catch (IllegalArgumentException e) {
                        throw new InvalidEnumValueException(
                                        "Invalid priority. Valid priorities are: "
                                                        + Arrays.toString(IssuePriority.values()));
                }
                issueRepository.save(issue);
                return issueMapper.toIssueResponse(issue);
        }
}
