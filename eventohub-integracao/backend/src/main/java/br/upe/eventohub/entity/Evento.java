package br.upe.eventohub.entity;

import br.upe.eventohub.entity.enums.Campus;
import br.upe.eventohub.entity.enums.TipoEvento;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "evento")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer ID;
    @Column(nullable = false)
    private String titulo;
    @Column(length = 2048)
    private String descricao;
    private LocalDate data;
    private LocalTime hora;
    // NOVO (integração): o front mostra horário de início e fim
    private LocalTime horaFim;
    // NOVO (integração): o front filtra por campus
    @Enumerated(EnumType.STRING)
    private Campus campus;
    // cascade: ao salvar o evento, o endereço é salvo junto
    @OneToOne(cascade = CascadeType.ALL)
    private Endereco local;
    private int capacidade_max;
    @Enumerated(EnumType.STRING)
    private TipoEvento tipoEvento;
    @ManyToOne
    @JoinColumn(name = "id_organizador")
    private Usuario organizador;
    @ManyToMany
    @JoinTable(
            name = "evento_categoria",
            joinColumns = @JoinColumn(name = "id_evento"),
            inverseJoinColumns = @JoinColumn(name = "id_categoria")
    )
    private List<Categoria> categorias;

}
