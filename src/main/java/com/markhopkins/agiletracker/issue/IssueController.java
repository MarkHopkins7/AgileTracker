package com.markhopkins.agiletracker.issue;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.markhopkins.agiletracker.issue.dto.CreateIssueRequest;
import com.markhopkins.agiletracker.issue.dto.IssueResponse;
import com.markhopkins.agiletracker.issue.dto.UpdateIssuePriorityRequest;
import com.markhopkins.agiletracker.issue.dto.UpdateIssueRequest;
import com.markhopkins.agiletracker.issue.dto.UpdateIssueStatusRequest;
import com.markhopkins.agiletracker.issue.dto.UpdateIssueTypeRequest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/issues")
public class IssueController {
    private final IssueService issueService;

    @GetMapping
    public ResponseEntity<List<IssueResponse>> findAllIssues(@RequestParam (required = false) Long sprintId) {
        return ResponseEntity.ok(issueService.findAllIssues(sprintId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssueResponse> findIssueById(@PathVariable Long id) {
        return ResponseEntity.ok(issueService.findIssueById(id));
    }

    @PostMapping
    public ResponseEntity<IssueResponse> createIssue(@RequestBody @Valid CreateIssueRequest request) {
        IssueResponse response = issueService.createIssue(request);
        return ResponseEntity.created(URI.create("/api/issues/" + response.getId())).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIssue(@PathVariable Long id) {
        issueService.deleteIssue(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<IssueResponse> updateIssue(@PathVariable Long id,
            @RequestBody @Valid UpdateIssueRequest request) {
        return ResponseEntity.ok(issueService.updateIssue(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<IssueResponse> updateIssueStatus(@PathVariable Long id,
            @RequestBody @Valid UpdateIssueStatusRequest request) {
        return ResponseEntity.ok(issueService.updateIssueStatus(id, request));
    }

    @PatchMapping("/{id}/type")
    public ResponseEntity<IssueResponse> updateIssueType(@PathVariable Long id,
            @RequestBody @Valid UpdateIssueTypeRequest request) {
        return ResponseEntity.ok(issueService.updateIssueType(id, request));
    }

    @PatchMapping("/{id}/priority")
    public ResponseEntity<IssueResponse> updateIssuePriority(@PathVariable Long id,
            @RequestBody @Valid UpdateIssuePriorityRequest request) {
        return ResponseEntity.ok(issueService.updateIssuePriority(id, request));
    }
}
