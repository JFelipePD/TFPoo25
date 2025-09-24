package pucrs.myflight.modelo;

public class Aeroporto extends EntidadeAerea {
    private double latitude;
    private double longitude;

    public Aeroporto(String codigo, String nome, double latitude, double longitude) {
        super(codigo, nome);
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }

    //criando aeroportos
    public static final Aeroporto POA = new Aeroporto("POA", "Salgado Filho", -29.9939, -51.1711);
    public static final Aeroporto GRU = new Aeroporto("GRU", "Guarulhos", -23.4321, -46.4697);
}
