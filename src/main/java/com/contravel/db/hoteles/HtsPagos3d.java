package com.contravel.db.hoteles;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Entity
@Table(name="hts_pagos_3d")
public class HtsPagos3d {
	
	@Id
	@Column
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	@Column
	private String estatus;
	@Column
	private String datos;
	@Column
	private String tipo;
}
