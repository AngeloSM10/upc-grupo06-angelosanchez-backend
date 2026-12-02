package com.empresa.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
public class CorsConfig {

	@Value("${app.cors.origins:http://localhost:4200}")
	private String origins;

	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		List<String> lista = new ArrayList<>(Arrays.stream(origins.split(","))
				.map(String::trim).filter(s -> !s.isEmpty()).toList());
		if (!lista.contains("http://localhost:4200")) {
			lista.add("http://localhost:4200");
		}
		CorsConfiguration cfg = new CorsConfiguration();
		cfg.setAllowedOrigins(lista);
		cfg.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		cfg.setAllowedHeaders(List.of("*"));
		cfg.setMaxAge(3600L);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", cfg);
		return source;
	}
}