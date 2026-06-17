import javax.swing.*;
import java.awt.*;

public class TelaPagamento extends JFrame {

    public TelaPagamento(Cliente cliente, Pedido pedido) {
        setTitle("Pagamento - Mesa " + pedido.getMesa().getNumero());
        setSize(420, 360);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.addActionListener(e -> {
            dispose();
            new TelaPedido(cliente, pedido).setVisible(true);
        });
        painelTopo.add(botaoVoltar);

        double total = pedido.calcularTotal();
        double bonus = cliente.getBonus();

        JPanel painelCentro = new JPanel();
        painelCentro.setLayout(new BoxLayout(painelCentro, BoxLayout.Y_AXIS));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JLabel labelTotal = new JLabel("Total da conta: R$ " + String.format("%.2f", total));
        JLabel labelBonus = new JLabel("Bonus disponivel: R$ " + String.format("%.2f", bonus));
        JCheckBox checkUsarBonus = new JCheckBox("Usar bonus no pagamento");
        checkUsarBonus.setEnabled(bonus > 0);

        JLabel labelTotalFinal = new JLabel("Valor a pagar: R$ " + String.format("%.2f", total));
        labelTotalFinal.setFont(new Font("Arial", Font.BOLD, 14));

        checkUsarBonus.addActionListener(e -> {
            double valorFinal = total;
            if (checkUsarBonus.isSelected()) {
                valorFinal = Math.max(0, total - bonus);
            }
            labelTotalFinal.setText("Valor a pagar: R$ " + String.format("%.2f", valorFinal));
        });

        JLabel labelFormaPagamento = new JLabel("Forma de pagamento:");
        JRadioButton radioCredito = new JRadioButton("Cartao de Credito", true);
        JRadioButton radioDebito = new JRadioButton("Cartao de Debito");
        ButtonGroup grupoPagamento = new ButtonGroup();
        grupoPagamento.add(radioCredito);
        grupoPagamento.add(radioDebito);

        JButton botaoConfirmar = new JButton("Confirmar Pagamento");
        botaoConfirmar.addActionListener(e -> {
            String tipoPagamento = radioCredito.isSelected() ? "Cartao de Credito" : "Cartao de Debito";
            boolean usarBonus = checkUsarBonus.isSelected();

            pedido.pagarConta(tipoPagamento, usarBonus);
            pedido.getMesa().liberarMesa();

            JOptionPane.showMessageDialog(this,
                    "Pagamento realizado com sucesso!\nForma: " + tipoPagamento +
                    "\nNovo bonus acumulado: R$ " + String.format("%.2f", cliente.getBonus()));

            dispose();
            new TelaUsuario(cliente).setVisible(true);
        });

        painelCentro.add(labelTotal);
        painelCentro.add(Box.createVerticalStrut(8));
        painelCentro.add(labelBonus);
        painelCentro.add(Box.createVerticalStrut(8));
        painelCentro.add(checkUsarBonus);
        painelCentro.add(Box.createVerticalStrut(12));
        painelCentro.add(labelFormaPagamento);
        painelCentro.add(radioCredito);
        painelCentro.add(radioDebito);
        painelCentro.add(Box.createVerticalStrut(12));
        painelCentro.add(labelTotalFinal);
        painelCentro.add(Box.createVerticalStrut(15));
        painelCentro.add(botaoConfirmar);

        add(painelTopo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);
    }
}
