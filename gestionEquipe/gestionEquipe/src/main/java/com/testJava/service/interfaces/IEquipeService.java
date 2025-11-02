package com.testJava.service.interfaces;

import java.util.List;

import com.testJava.entities.Equipe;
import org.springframework.data.domain.Page;

public interface IEquipeService {
	List<Equipe> findAll();

	Equipe findOne(Long id);

	Equipe findById(Long id);

	Equipe save(Equipe role);

	void delete(Long id);

	Page<Equipe> getEquipesPaged(int page, int size, String sortBy, String direction);

	Equipe createEquipe(Equipe equipe);
}
