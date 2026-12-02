package com.empresa.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservaGraficoDto {
	private String etiqueta;   // estado / mesa / mes (yyyy-MM)
	private long cantidad;     // número de reservas
	private long personas;     // suma de personas
}