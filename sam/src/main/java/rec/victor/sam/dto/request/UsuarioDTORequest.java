package rec.victor.sam.dto.request;

import rec.victor.sam.entity.Role;

import java.util.Set;

public class UsuarioDTORequest {

    private String nome;

    private String login;

    private String senha;

    private Integer status;

    private Role role;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Set<Role> getRole() {
        return (Set<Role>) role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
