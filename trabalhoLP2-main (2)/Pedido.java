import java.util.ArrayList;

public class Pedido {
    private Cliente cliente;
    private Mesa mesa;
    private ArrayList<ItemPedido> itens;
    private boolean aberto;
    private boolean entregue;

    public Pedido(Cliente cliente, Mesa mesa) {
        this.cliente = cliente;
        this.mesa = mesa;
        this.itens = new ArrayList<>();
        this.aberto = true;
        this.entregue = false;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Mesa getMesa() { 
        return mesa;
    }

    public boolean getStatus() {
        return aberto;
    }

    public ArrayList<ItemPedido> getItens() {
        return itens;
    }

    public boolean isEntregue() {
        return entregue;
    }

    public void entregar() {
        this.entregue = true;
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public void removerItem(ItemPedido item) {
        itens.remove(item);
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido i : itens) {
            total += i.calcularSubtotal();
        }
        return total;
    }

    public void pagarConta(String tipoPagamento, boolean usarBonus) {
        double total = calcularTotal();

        if (usarBonus) {
            double bonus = cliente.getBonus();
            double abatimento = Math.min(bonus, total);
            total -= abatimento;
            cliente.usarBonus(abatimento);
        }

        cliente.adicionarBonus(total);
        this.aberto = false;

        System.out.println("Mesa: " + mesa.getNumero());
        System.out.println("Pagamento realizado com " + tipoPagamento);
        System.out.println("Total pago: " + total);
    }
}
