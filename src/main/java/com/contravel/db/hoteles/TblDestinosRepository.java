package com.contravel.db.hoteles;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TblDestinosRepository extends JpaRepository<TblDestinos, String>{
	
	TblDestinos findByCve(String cve);
	
	List<TblDestinos> findByLatitudIsNull();
	
	List<TblDestinos> findByLatitudIsNullAndIdGreaterThan(Integer id);
}
