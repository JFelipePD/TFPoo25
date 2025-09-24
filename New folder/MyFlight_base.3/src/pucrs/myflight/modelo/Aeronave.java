package pucrs.myflight.modelo;

public class Aeronave extends EntidadeAerea {
    private int capacidade;

    public Aeronave(String codigo, String descricao, int capacidade) {
        super(codigo, descricao);
        this.capacidade = capacidade;
    }

    public int getCapacidade() { return capacidade; }

    @Override
    public String toString() {
        return super.toString() + " | Capacidade: " + capacidade;
    }
    
//criando aeronaves
    public static final Aeronave E190 = new Aeronave("E190", "Embraer 190", 100);
    public static final Aeronave A320 = new Aeronave("A320", "Airbus A320", 180);
    public static final Aeronave B737 = new Aeronave("B737", "Boeing 737", 200);
}
