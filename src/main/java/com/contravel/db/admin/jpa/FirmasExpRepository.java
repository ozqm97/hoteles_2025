package com.contravel.db.admin.jpa;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface FirmasExpRepository extends CrudRepository<FirmasExpModelo, Integer>{

	List<FirmasExpModelo> findByNumClienteAndEstatusRegistroOrderByIdDesc(String idCliente, String estatus);
	
}
