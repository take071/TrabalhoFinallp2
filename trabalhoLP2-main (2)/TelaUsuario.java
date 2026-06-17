import javax.swing.*;
import java.awt.*;

public class TelaUsuario extends JFrame {

    public TelaUsuario(Cliente cliente) {
        setTitle("Area do Cliente");
        setSize(420, 360);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.addActionListener(e -> {
            dispose();
            new TelaPrincipal().setVisible(true);
        });
        painelTopo.add(botaoVoltar);

        JLabel labelBemVindo = new JLabel("Bem-vindo, " + cliente.getNome() + "!", SwingConstants.CENTER);
        labelBemVindo.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel labelBonus = new JLabel("Bonus disponivel: R$ " + String.format("%.2f", cliente.getBonus()), SwingConstants.CENTER);

        Pedido pedidoAberto = TelaPrincipal.buscarPedidoAbertoPorCliente(cliente);
        JLabel labelMesa = new JLabel(
                pedidoAberto != null ? "Mesa atual: " + pedidoAberto.getMesa().getNumero() : "Nenhuma mesa aberta",
                SwingConstants.CENTER
        );

        JPanel painelCentro = new JPanel(new GridLayout(6, 1, 8, 8));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton botaoCardapio = new JButton("Cardapio");
        JButton botaoFazerPedido = new JButton("Fazer Pedido");
        JButton botaoFecharConta = new JButton("Fechar Conta");

        botaoCardapio.addActionListener(e -> {
            dispose();
            new TelaCardapio(cliente).setVisible(true);
        });

        botaoFazerPedido.addActionListener(e -> {
            Pedido pedido = TelaPrincipal.buscarPedidoAbertoPorCliente(cliente);
            if (pedido == null) {
                Mesa mesaLivre = TelaPrincipal.buscarMesaLivre();
                if (mesaLivre == null) {
                    JOptionPane.showMessageDialog(this, "Nao ha mesas livres no momento.");
                    return;
                }
                pedido = new Pedido(cliente, mesaLivre);
                mesaLivre.ocuparMesa(pedido);
                TelaPrincipal.listaPedidos.add(pedido);
            }
            Pedido pedidoFinal = pedido;
            dispose();
            new TelaPedido(cliente, pedidoFinal).setVisible(true);
        });

        botaoFecharConta.addActionListener(e -> {
            Pedido pedido = TelaPrincipal.buscarPedidoAbertoPorCliente(cliente);
            if (pedido == null || pedido.getItens().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nao ha conta aberta com itens para fechar.");
                return;
            }
            dispose();
            new TelaPagamento(cliente, pedido).setVisible(true);
        });

        painelCentro.add(labelBemVindo);
        painelCentro.add(labelBonus);
        painelCentro.add(labelMesa);
        painelCentro.add(botaoCardapio);
        painelCentro.add(botaoFazerPedido);
        painelCentro.add(botaoFecharConta);

        add(painelTopo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);
    }
}
