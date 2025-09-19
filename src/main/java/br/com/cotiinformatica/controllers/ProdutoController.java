package br.com.cotiinformatica.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cotiinformatica.dtos.CadastrarProdutoRequest;
import br.com.cotiinformatica.dtos.CadastrarProdutoResponse;
import br.com.cotiinformatica.dtos.ConsultarProdutoResponse;
import br.com.cotiinformatica.repositories.ProdutoRepository;
import br.com.cotiinformatica.services.ProdutoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/produtos")
@Tag(name = "Controle de produtos", 
description = "Serviços para gerenciamento de dados de produtos.")
public class ProdutoController {
	//injeção de dependência
		@Autowired ProdutoService produtoService;
		@Autowired ProdutoRepository produtoRepository;
		@Autowired ModelMapper mapper;
		
		@PostMapping("cadastrar")
		public CadastrarProdutoResponse criar(@RequestBody @Valid CadastrarProdutoRequest request) {
			return produtoService.criarProduto(request);
		}
		
		@GetMapping("consultar")
		public List<ConsultarProdutoResponse> get() {
			var produtos = produtoRepository.findAll();
			
			//copiando os dados de uma lista de produtos (entidade) 
			//para uma lista da classe ConsultarProdutoResponse
			return produtos //lista com os produtos do banco de dados
					.stream() //percorrendo cada produto
					.map(produto -> mapper.map(produto, ConsultarProdutoResponse.class)) //copiando para o DTO
					.collect(Collectors.toList()); //retornando a lista de DTOs;
		}
}