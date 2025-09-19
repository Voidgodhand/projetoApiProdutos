package br.com.cotiinformatica.services;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.dtos.CadastrarProdutoRequest;
import br.com.cotiinformatica.dtos.CadastrarProdutoResponse;
import br.com.cotiinformatica.entities.Produto;
import br.com.cotiinformatica.repositories.ProdutoRepository;

@Service
public class ProdutoService {
	
	//Injeção de dependência
	@Autowired ProdutoRepository produtoRepository;
	
	public CadastrarProdutoResponse criarProduto(CadastrarProdutoRequest request) {
		
		var produto = new Produto(); //instanciando a entidade
		
		produto.setNome(request.getNome()); //capturando nome
		produto.setPreco(request.getPreco()); //capturando preço
		produto.setQuantidade(request.getQuantidade()); //capturando quantidade
		produto.setDataHoraCadastro(LocalDateTime.now());
		
		//gravar o produto no banco de dados
		produtoRepository.save(produto);
		
		//retornar os dados de resposta
		var response = new CadastrarProdutoResponse();
		response.setId(produto.getId());
		response.setNome(produto.getNome());
		response.setPreco(produto.getPreco());
		response.setQuantidade(produto.getQuantidade());
		response.setDataHoraCadastro(produto.getDataHoraCadastro());
		return response; //retornando e finalizando
	}
}
