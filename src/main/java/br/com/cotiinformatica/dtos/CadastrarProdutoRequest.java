package br.com.cotiinformatica.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CadastrarProdutoRequest {

	@NotBlank(message = "Nome é obrigatório.")
    @Size(max = 100, message = "Nome deve ter até 100 caracteres.")
    private String nome;
	
	@NotNull(message = "Preço é obrigatório.")
	private Double preco;
    
	
	@NotNull(message = "Quantidade é obrigatória.")
    private Integer quantidade;
}
