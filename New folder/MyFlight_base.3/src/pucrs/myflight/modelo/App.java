package pucrs.myflight.modelo;

import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {

        

        // Criando rotas
        Rota rota1 = new Rota(CiaAerea.LATAM, Aeroporto.POA, Aeroporto.GRU, Aeronave.E190);
        Rota rota2 = new Rota(CiaAerea.AZUL, Aeroporto.GRU, Aeroporto.POA, Aeronave.A320);

        // Criando voos
        Voo voo1 = new Voo(rota1, LocalDateTime.of(2025,9,25,14,30), 120, "Confirmado");
        Voo voo2 = new Voo(rota2, LocalDateTime.of(2025,9,26,9,0), 110, "Confirmado");
        Voo voo3 = new Voo(rota1, null, 125, "Confirmado");

        // mostrando os voos
        System.out.println(voo1);
        System.out.println(voo2);
        System.out.println(voo3);

        
}
}
