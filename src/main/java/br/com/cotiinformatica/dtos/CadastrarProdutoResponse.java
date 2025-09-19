package br.com.cotiinformatica.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;

@Data
public class CadastrarProdutoResponse {

	private UUID id;
	private String nome;
	private Double preco;
	private Integer quantidade;
	private LocalDateTime dataHoraCadastro;
}
