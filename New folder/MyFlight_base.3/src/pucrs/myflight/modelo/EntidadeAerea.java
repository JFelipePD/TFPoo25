package pucrs.myflight.modelo;

public abstract class EntidadeAerea {
    protected String codigo;
    protected String nome;

    public EntidadeAerea(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return codigo + " - " + nome;
    }
}
