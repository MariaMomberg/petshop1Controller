package com.petshop1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.petshop1.entities.Endereco;
import com.petshop1.service.EnderecoService;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {
	private final EnderecoService enderecoService;
	public EnderecoController (EnderecoService enderecoService) {
		this.enderecoService = enderecoService;
	}
	@GetMapping ("/")
	public ResponseEntity<List<Endereco>> getAllEndereco() {
		List<Endereco> enderecos = enderecoService.getAllEndereco();
		return ResponseEntity.ok(enderecos);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Endereco> getEnderecoById(@PathVariable Long id) {
		Endereco endereco = enderecoService.getEnderecoById(id);
		if (endereco !=null) {
			return ResponseEntity.ok(endereco);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@PostMapping("/")
	public ResponseEntity<Endereco> criarEndereco(@RequestBody Endereco endereco) {
		Endereco criarEndereco = enderecoService.saveEndereco(endereco);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarEndereco);
	}
	@PutMapping("/{id}")
	public ResponseEntity<Endereco> alteraEndereco(@PathVariable Long id,
			@RequestBody Endereco endereco) {
		Endereco alteraEndereco = enderecoService.alteraEndereco(id, endereco);
		if(alteraEndereco !=null) {
			return ResponseEntity.ok(alteraEndereco);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteEndereco (@PathVariable Long id) {
		boolean deleted = enderecoService.deleteEndereco(id);
		if(deleted) {
			return ResponseEntity.ok().body("Usuário apagado com Sucesso!");
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	}
