package pucrs.myflight.modelo;

public class CiaAerea extends EntidadeAerea {
    public CiaAerea(String codigo, String nome) {
        super(codigo, nome);
    }

    //criando cias
    public static final CiaAerea LATAM = new CiaAerea("LAT", "LATAM");
    public static final CiaAerea AZUL  = new CiaAerea("AZU", "AZUL");
    public static final CiaAerea GOL   = new CiaAerea("GOL", "GOL");
}
