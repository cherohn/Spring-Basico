package com.estudosSpring.estudosapi.controller;


import com.estudosSpring.estudosapi.model.Product;
import com.estudosSpring.estudosapi.repository.ProdutoRepository;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProductController {

    private ProdutoRepository produtoRepository;

    public ProductController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    /*
    @PostMapping
    public void save(@RequestBody Product product){
        System.out.println("Produto Recebido: " + product);
    }
     */


    // Caso queira retornar objetos podemos fazer dessa forma para o json do postman
    @PostMapping
    public Product save(@RequestBody Product product){
        System.out.println("Produto Recebido: " + product);

        //Gerando o id aleatorio do produto
        var id = UUID.randomUUID().toString();
        product.setId(id);

        produtoRepository.save(product);
        return product;
    }

    @GetMapping("{id}")
    public Product obterPorId(@PathVariable("id") String id){
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("{id}")
    public void deletar(@PathVariable String id){
        produtoRepository.deleteById(id);
    }

    @PutMapping("{id}")
    public void atualizar(@PathVariable String id, @RequestBody Product product){
        product.setId(id);
        produtoRepository.save(product);
    }

    @GetMapping
    public List<Product> buscar(@RequestParam String nome){
        return produtoRepository.findByNome(nome);

    }

}
