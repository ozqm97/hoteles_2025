package com.contravel.db.hoteles;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HtsPagos3dRepository extends JpaRepository<HtsPagos3d, Integer>{
	HtsPagos3d findByIdAndEstatus(Integer id,String estatus);
}
