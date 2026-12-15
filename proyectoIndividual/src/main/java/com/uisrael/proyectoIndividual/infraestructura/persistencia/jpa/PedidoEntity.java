package com.uisrael.proyectoIndividual.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idPedidos;
	private ClientesEntity cliente;
	private SucursalEntity sucursal;
	private UsuarioEntity vendedor;
	private String canalVenta;
	private String estadoPedido;
	private BigDecimal subtotal;
	private BigDecimal descuentoAplicado;
	private BigDecimal total;
	private LocalDateTime fechaPedido;
}
