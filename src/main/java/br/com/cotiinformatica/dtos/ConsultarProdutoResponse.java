package br.com.cotiinformatica.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class ConsultarProdutoResponse {
	private UUID id;
	private String nome;
	private Double preco;
	private Integer quantidade;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
	private LocalDateTime dataHoraCadastro;
}
