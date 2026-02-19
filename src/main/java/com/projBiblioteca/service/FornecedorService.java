package com.projBiblioteca.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projBiblioteca.entity.Fornecedor;
import com.projBiblioteca.entity.Livro;
import com.projBiblioteca.repository.FornecedorRepository;

@Service
public class FornecedorService {

	final private FornecedorRepository fornecedorRepository;

	public FornecedorService(FornecedorRepository fornecedoroRepository) {
		this.fornecedorRepository = fornecedorRepository;
	}
	
	public Fornecedor<Fornecedor> buscarTodosFornecedor(){
		return fornecedorRepository.findAll();
	}
	
	public Fornecedor buscarFornecedorPorId(Long id){
		  Optional <Fornecedor> fornecedor = fornecedorRepository.findById(id);
	        return fornecedor.orElse(null);
	}
	
	public Fornecedor salvarFornecedor(Fornecedor atFornecedor) {
		return fornecedorRepository.save(atFornecedor);
	}
	
	public Fornecedor atualizarFornecedor(Long id, Livro atFornecedor) {
		Optional <Fornecedor> exeFornecedor = fornecedorRepository.findById(id);
		if(exeFornecedoro.isPresent()) {
			atFornecedor.setId(id);
			return fornecedorRepository.save(atFornecedor);
		}
		else {
			return null;
		}
	}
	
	public Boolean apagarFornecedor(Long id) {
		Optional<Fornecedor> exeFornecedor = fornecedorRepository.findById(id);
		if(exeFornecedor.isPresent()) {
			fornecedorRepository.deleteById(id);
			return true;
		}
		return false;
	}
	

}
}
