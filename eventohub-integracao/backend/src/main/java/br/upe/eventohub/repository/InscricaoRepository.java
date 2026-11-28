package br.upe.eventohub.repository;

import br.upe.eventohub.entity.Evento;
import br.upe.eventohub.entity.Inscricao;
import br.upe.eventohub.entity.Usuario;
import br.upe.eventohub.entity.enums.StatusInscricao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InscricaoRepository extends JpaRepository<Inscricao, Integer> {

    // Vagas ocupadas: inscrições do evento que não foram canceladas
    long countByEventoAndStatusInscricaoNot(Evento evento, StatusInscricao status);

    // O usuário já está inscrito neste evento?
    boolean existsByEventoAndUsuario(Evento evento, Usuario usuario);

    // Inscrições do usuário logado
    List<Inscricao> findByUsuario(Usuario usuario);
}
