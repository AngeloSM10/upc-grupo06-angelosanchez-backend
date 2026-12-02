package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

	// Consulta por 2 campos: cliente (texto parcial) y estado (-1 = todos)
	@Query("SELECT r FROM Reserva r "
			+ "WHERE (:cliente = '' OR LOWER(CONCAT(r.usuario.nombres, ' ', r.usuario.apellidos)) LIKE LOWER(CONCAT('%', :cliente, '%'))) "
			+ "AND (:estado = -1 OR r.estadoReserva.idDataCatalogo = :estado) "
			+ "ORDER BY r.fechaReserva DESC")
	List<Reserva> consultaDinamica(@Param("cliente") String cliente, @Param("estado") int estado);

	@Query("SELECT r.estadoReserva.descripcion, COUNT(r), SUM(r.numeroPersonas) FROM Reserva r "
			+ "GROUP BY r.estadoReserva.idDataCatalogo, r.estadoReserva.descripcion "
			+ "ORDER BY r.estadoReserva.idDataCatalogo")
	List<Object[]> graficoPorEstado();

	@Query("SELECT r.mesa.numeroMesa, COUNT(r), SUM(r.numeroPersonas) FROM Reserva r "
			+ "GROUP BY r.mesa.idMesa, r.mesa.numeroMesa ORDER BY r.mesa.idMesa")
	List<Object[]> graficoPorMesa();

	@Query("SELECT YEAR(r.fechaReserva), MONTH(r.fechaReserva), COUNT(r), SUM(r.numeroPersonas) FROM Reserva r "
			+ "GROUP BY YEAR(r.fechaReserva), MONTH(r.fechaReserva) "
			+ "ORDER BY YEAR(r.fechaReserva), MONTH(r.fechaReserva)")
	List<Object[]> graficoPorMes();
}