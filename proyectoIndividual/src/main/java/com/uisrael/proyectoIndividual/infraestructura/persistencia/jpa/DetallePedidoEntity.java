package com.uisrael.proyectoIndividual.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name ="detalle_pedidios")
public class DetallePedidoEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idDetalle;
	private PedidoEntity pedido;
	private InventarioSucursalEntity inventario;
	private Integer cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal subtotalLinea;
}
