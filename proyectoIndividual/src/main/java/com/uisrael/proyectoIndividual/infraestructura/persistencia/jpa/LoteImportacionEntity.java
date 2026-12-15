package com.uisrael.proyectoIndividual.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "lotes_importacion")
public class LoteImportacionEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idLote;
	private ProductoEntity producto;
	private String codigoLote;
	private LocalDate fechaIngreso;
	private BigDecimal costoImportacion;
	private String estadoCalidad;
}
