package com.markhopkins.agiletracker.sprint;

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

import com.markhopkins.agiletracker.sprint.dto.SprintRequest;
import com.markhopkins.agiletracker.sprint.dto.SprintResponse;

import org.springframework.validation.annotation.Validated;

import com.markhopkins.agiletracker.validation.OnCreate;
import com.markhopkins.agiletracker.validation.OnUpdate;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/sprints")
public class SprintController {
    private final SprintService sprintService;

    @GetMapping
    public ResponseEntity<List<SprintResponse>> findAllSprintsByKeyword(@RequestParam(required = false) String keyword){
        return ResponseEntity.ok(sprintService.findSprintsByKeyword(keyword));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSprint(@PathVariable Long id){
        sprintService.deleteSprint(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SprintResponse> findSprintById(@PathVariable Long id) {
        return ResponseEntity.ok(sprintService.findSprintById(id));
    }
    
    @PostMapping
    public ResponseEntity<SprintResponse> createSprint(@RequestBody @Validated(OnCreate.class) SprintRequest request){
        SprintResponse response = sprintService.createSprint(request);
        return ResponseEntity.created(URI.create("/api/sprints/" + response.getId())).body(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SprintResponse> updateSprint(@PathVariable Long id, @RequestBody @Validated(OnUpdate.class) SprintRequest request){
        return ResponseEntity.ok(sprintService.updateSprint(id, request));
    }
}
