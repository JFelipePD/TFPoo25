package pucrs.myflight.modelo;

import java.time.LocalDateTime;

public class Voo {
    private Rota rota;
    private LocalDateTime dataHora;
    private int duracao;
    private String estado;

    public Voo(Rota rota, LocalDateTime dataHora, int duracao, String estado) {
        this.rota = rota;
        this.dataHora = (dataHora != null) ? dataHora : LocalDateTime.of(2016,8,12,12,0);
        this.duracao = duracao;
        this.estado = estado;
    }

    public Rota getRota() { return rota; }
    public LocalDateTime getDataHora() { return dataHora; }
    public int getDuracao() { return duracao; }
    public String getEstado() { return estado; }

    @Override
    public String toString() {
        return "Voo: " + rota + " | Data/Hora: " + dataHora + " | Duração: " + duracao + " min | Estado: " + estado;
    }
}
