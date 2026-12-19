package com.gestionBudgetaire.api.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestionBudgetaire.api.model.Movement;
import com.gestionBudgetaire.api.model.Project;
import com.gestionBudgetaire.api.service.MovementService;
import com.gestionBudgetaire.api.service.ProjectService;

@RestController
@RequestMapping("/projects/{projectId}/movements")
public class MovementController {

	private final MovementService movementService;
	private final ProjectService projectService;

	MovementController(MovementService movementService, ProjectService projectService) {
		this.movementService = movementService;
		this.projectService = projectService;
	}
	
	@GetMapping
	public Iterable<Movement> getMovementByProject(@PathVariable Integer projectId){
		return movementService.findMovementByProject(projectId);
	}
	
	@GetMapping("/{id}")
	public Movement getMovementById(@PathVariable Integer projectId, @PathVariable Integer id) {
		return movementService.findMovementById(projectId, id);
	}
	
	@DeleteMapping("/{id}")
	public void deleteMovement(@PathVariable Integer projectId, @PathVariable Integer id) {
		movementService.deleteMovement(projectId, id);
	}
	
	@PostMapping
	public Movement createMovement(@PathVariable Integer projectId, @RequestBody Movement movement) {
		Project project = projectService.findProjectById(projectId);
		return movementService.createMovement(project, movement);
	}
	
	@PutMapping("/{id}")
	public Movement updateMovement(@PathVariable Integer projectId, @PathVariable Integer id, @RequestBody Movement movement) {
		return movementService.updateMovement(projectId, id, movement);
	}
	
}
