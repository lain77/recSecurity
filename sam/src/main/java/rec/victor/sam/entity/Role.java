package rec.victor.sam.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Integer id;
    @Column(name = "role_nome")
    @Enumerated(EnumType.STRING)
    private RoleName nome;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public RoleName getName() {
        return nome;
    }

    public void setName(RoleName nome) {
        this.nome = nome;
    }
}
