package com.gestionBudgetaire.api.service;

import org.springframework.stereotype.Service;

import com.gestionBudgetaire.api.DTO.FinancialSituationDTO;
import com.gestionBudgetaire.api.exception.ResourceNotFoundException;
import com.gestionBudgetaire.api.model.Project;
import com.gestionBudgetaire.api.repository.MovementRepository;
import com.gestionBudgetaire.api.repository.ProjectRepository;

@Service
public class ProjectService {

	private final ProjectRepository projectRepository;
	private final MovementRepository movementRepository;

	ProjectService(ProjectRepository projectRepository, MovementRepository movementRepository) {
		this.projectRepository = projectRepository;
		this.movementRepository = movementRepository;
	}
	
	
	public FinancialSituationDTO getFinancialSituation(int projectId) {
		Project project = findProjectById(projectId);
		
		double totalEntrees = movementRepository.getTotalEntrees(projectId);
		double totalSorties =movementRepository.getTotalSorties(projectId);
		double solde = totalEntrees - totalSorties;
		double budgetRestant = project.getBudget() - totalSorties;
		return new FinancialSituationDTO(totalEntrees, totalSorties, solde, budgetRestant);
	}
	
	public Project saveProject(Project project) {
		return projectRepository.save(project);
	}
	
	public Project updateProject(int id, Project projectDetails) {
		Project project = findProjectById(id);
		
		if(projectDetails.getName() != null) project.setName(projectDetails.getName());
		if(projectDetails.getDescription() != null) project.setDescription(projectDetails.getDescription());
		if(projectDetails.getBudget() != 0) project.setBudget(projectDetails.getBudget());
		if(projectDetails.getStartDate() != null) project.setStartDate(projectDetails.getStartDate());
		if(projectDetails.getEndDate() != null) project.setEndDate(projectDetails.getEndDate());
		if(projectDetails.getStatut() != null) project.setStatut(projectDetails.getStatut());
		
		return projectRepository.save(project);
	}
	
	public Iterable<Project> findAllProject() {
		return projectRepository.findAll();
	}
	
	public Project findProjectById(int id) {
		return projectRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Projet introuvable id=" + id));
	}
	
	public void deleteProject(int id) {
		if(!projectRepository.existsById(id)) {
			throw new ResourceNotFoundException("Projet introuvable id=" + id);
		}
		projectRepository.deleteById(id);
	}
	
}
