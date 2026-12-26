package com.gestionBudgetaire.api.service;

import org.springframework.stereotype.Service;

import com.gestionBudgetaire.api.exception.ResourceNotFoundException;
import com.gestionBudgetaire.api.model.Movement;
import com.gestionBudgetaire.api.model.Project;
import com.gestionBudgetaire.api.repository.MovementRepository;

@Service
public class MovementService {

	private final MovementRepository movementRepository;

	MovementService(MovementRepository movementRepository) {
		this.movementRepository = movementRepository;
	}

	public Iterable<Movement> findMovementByProject(int projectId){
		return movementRepository.findByProjectId(projectId);
	}
	
	public Movement createMovement(Project project, Movement movement) {
		movement.setProject(project);
		return movementRepository.save(movement);
	}
	
	public Movement updateMovement(int projectId, int id, Movement movementDetails) {
		Movement movement = findMovementById(projectId, id);
		
		if (movementDetails.getName() != null) movement.setName(movementDetails.getName());
        if (movementDetails.getLibelle() != null) movement.setLibelle(movementDetails.getLibelle());
        if (movementDetails.getMontant() != 0) movement.setMontant(movementDetails.getMontant());
        if (movementDetails.getType() != null) movement.setType(movementDetails.getType());
        if (movementDetails.getDate() != null) movement.setDate(movementDetails.getDate());
        if (movementDetails.getDescription() != null) movement.setDescription(movementDetails.getDescription());
		
		return movementRepository.save(movement);
	}
	
	public Movement findMovementById(int projectId, int id) {
		Movement movement = movementRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Movement introuvable id=" + id));
		if(movement.getProject().getId() != projectId) {
			throw new ResourceNotFoundException("Aucun Movement " + id + " pour le projet " + projectId);
		}
		return movement;
	}
	
	public void deleteMovement(int projectId, int id) {
		Movement movement = findMovementById(projectId, id);
		movementRepository.delete(movement);
	}
	
}
