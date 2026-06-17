public class Bebida extends ItemCardapio {
    private String fornecedor;
    private String volume;

    public Bebida(String nome, double preco, String fornecedor, String volume) {
        super(nome, preco);
        this.fornecedor = fornecedor;
        this.volume = volume;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public String getVolume() {
        return volume;
    }

    public void setVolume(String volume) {
        this.volume = volume;
    }

    @Override
    public String getTipo() {
        return "Bebida";
    }

    @Override
    public String getDetalhe() {
        return "Fornecedor: " + fornecedor + " | " + volume;
    }
}