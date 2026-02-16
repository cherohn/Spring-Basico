package com.estudosSpring.estudosapi.repository;

import com.estudosSpring.estudosapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProdutoRepository extends JpaRepository<Product, String> {

    List<Product> findByNome(String nome);

    List<Product> nome(String nome);
}
