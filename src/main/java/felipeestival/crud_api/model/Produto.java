package felipeestival.crud_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "produto")
public class Produto {
    @Id
    private String id;
    private String nome;
    private String descricao;
    private Double precoUnitario;
    private int quantidadeEstoque;
}
