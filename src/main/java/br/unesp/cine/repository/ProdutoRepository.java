package br.unesp.cine.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import br.unesp.cine.model.Produto;

@Repository
public interface ProdutoRepository extends CrudRepository<Produto, Long>{
    
}
