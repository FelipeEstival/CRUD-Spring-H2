package felipeestival.crud_api.controller;

import felipeestival.crud_api.model.Produto;
import felipeestival.crud_api.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/produtos")
public class produtoController {

    private ProdutoRepository produtoRepository;

    public produtoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping("/post")
    public void create(@RequestBody Produto produto){

        // gera um ID aleatório e salva no produto recebido da requisição
        String idAleatorio = UUID.randomUUID().toString();
        produto.setId(idAleatorio);

        produtoRepository.save(produto);
    }

    @GetMapping("/get/{id}")
    public Produto read(@PathVariable("id") String id){
        return produtoRepository.findById(id).orElse(null);
    }

}
