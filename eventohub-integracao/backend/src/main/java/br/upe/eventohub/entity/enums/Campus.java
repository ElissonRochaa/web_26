package br.upe.eventohub.entity.enums;

// NOVO (integração): o front filtra os eventos por campus
public enum Campus {
    RECIFE("Recife"),
    GARANHUNS("Garanhuns");

    private final String nome;   // como o nome aparece na tela

    Campus(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
