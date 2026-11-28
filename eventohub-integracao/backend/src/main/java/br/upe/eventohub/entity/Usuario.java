package br.upe.eventohub.entity;

import br.upe.eventohub.dtos.UsuarioRequestDTO;
import br.upe.eventohub.entity.enums.Perfil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ID;
    private String nome;
    @Column(unique = true, nullable = false)
    private String email;
    private String telefone;
    private String senha;
    @Enumerated(EnumType.STRING)
    private Perfil perfil;
    @OneToMany(mappedBy = "organizador")
    List<Evento> eventosOrganizados;

    public Usuario(UsuarioRequestDTO dto){
        this.setNome(dto.nome());
        this.setEmail(dto.email());
        this.setSenha(dto.senha());
        this.setTelefone(dto.telefone());
    }

    // ---------- UserDetails (aula de segurança) ----------

    // O prefixo ROLE_ é exigido pelo hasRole(...)
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + perfil.name()));
    }

    @Override
    public String getPassword() {
        return senha;
    }

    // O "username" do EventoHub é o e-mail
    @Override
    public String getUsername() {
        return email;
    }
}
