package com.contravel.db.admin.jpa;

import java.util.Date;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface AgenciasRepository extends CrudRepository<AgenciaModelo, Integer>{
	
	public List<AgenciaModelo> findByFchIngreso(Date fecha);
	public List<AgenciaModelo> findByEstatus(String estatus);
	public AgenciaModelo findTopByNumCliente(String numCliente);
	public List<AgenciaModelo> findByNumClienteStartingWith(String numCliente);
	
	@Query("SELECT a FROM AgenciaModelo a WHERE a.estatus = 'ACTIVA' and a.fchIngreso >= ?1")
	public List<AgenciaModelo> findByStartDateAfter(Date fecha, Sort sort);
}
