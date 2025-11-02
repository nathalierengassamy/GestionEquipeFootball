package com.testJava.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.testJava.entities.Equipe;

@Repository
public interface EquipeRepository extends JpaRepository<Equipe,Long>{
    Equipe findById(long id);
    Page<Equipe> findAll(Pageable pageable);

}
