package com.contravel.db.hoteles;

import org.springframework.data.repository.CrudRepository;

public interface ParametersHotelesRepository extends CrudRepository<ParametersHoteles, String>{
	
	ParametersHoteles findByNombre(String nombre);
}
