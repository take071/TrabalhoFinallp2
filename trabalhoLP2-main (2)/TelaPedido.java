import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaPedido extends JFrame {

    private DefaultTableModel modeloCardapio;
    private DefaultTableModel modeloPedido;
    private JLabel labelTotal;
    private Pedido pedido;

    public TelaPedido(Cliente cliente, Pedido pedido) {
        this.pedido = pedido;

        setTitle("Fazer Pedido - Mesa " + pedido.getMesa().getNumero());
        setSize(650, 560);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton botaoVoltar = new JButton("Voltar");
        botaoVoltar.addActionListener(e -> {
            dispose();
            new TelaUsuario(cliente).setVisible(true);
        });
        painelTopo.add(botaoVoltar);

        JPanel painelCardapio = new JPanel(new BorderLayout());
        painelCardapio.setBorder(BorderFactory.createTitledBorder("Cardapio"));

        modeloCardapio = new DefaultTableModel(new Object[]{"Nome", "Preco"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaCardapio = new JTable(modeloCardapio);
        for (ItemCardapio item : TelaPrincipal.cardapio.listarItens()) {
            modeloCardapio.addRow(new Object[]{item.getNome(), String.format("%.2f", item.getPreco())});
        }

        JPanel painelAdicionar = new JPanel(new FlowLayout());
        JSpinner spinnerQuantidade = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
        JButton botaoAdicionar = new JButton("Adicionar ao Pedido");
        painelAdicionar.add(new JLabel("Quantidade:"));
        painelAdicionar.add(spinnerQuantidade);
        painelAdicionar.add(botaoAdicionar);

        painelCardapio.add(new JScrollPane(tabelaCardapio), BorderLayout.CENTER);
        painelCardapio.add(painelAdicionar, BorderLayout.SOUTH);

        botaoAdicionar.addActionListener(e -> {
            int linha = tabelaCardapio.getSelectedRow();
            if (linha < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um item do cardapio.");
                return;
            }
            ItemCardapio item = TelaPrincipal.cardapio.listarItens().get(linha);
            int quantidade = (Integer) spinnerQuantidade.getValue();
            pedido.adicionarItem(new ItemPedido(item, quantidade));
            atualizarPedido();
        });

        JPanel painelPedido = new JPanel(new BorderLayout());
        painelPedido.setBorder(BorderFactory.createTitledBorder("Pedido Atual"));

        modeloPedido = new DefaultTableModel(new Object[]{"Item", "Qtd", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabelaPedido = new JTable(modeloPedido);

        labelTotal = new JLabel("Total: R$ 0,00", SwingConstants.RIGHT);
        labelTotal.setFont(new Font("Arial", Font.BOLD, 14));

        JButton botaoRemover = new JButton("Remover Item Selecionado");
        JButton botaoFecharConta = new JButton("Fechar Conta");

        botaoRemover.addActionListener(e -> {
            int linha = tabelaPedido.getSelectedRow();
            if (linha < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um item do pedido para remover.");
                return;
            }
            pedido.removerItem(pedido.getItens().get(linha));
            atualizarPedido();
        });

        botaoFecharConta.addActionListener(e -> {
            if (pedido.getItens().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Adicione pelo menos um item antes de fechar a conta.");
                return;
            }
            dispose();
            new TelaPagamento(cliente, pedido).setVisible(true);
        });

        JPanel painelBotoesPedido = new JPanel(new FlowLayout());
        painelBotoesPedido.add(botaoRemover);
        painelBotoesPedido.add(botaoFecharConta);

        JPanel painelSulPedido = new JPanel(new BorderLayout());
        painelSulPedido.add(labelTotal, BorderLayout.NORTH);
        painelSulPedido.add(painelBotoesPedido, BorderLayout.SOUTH);

        painelPedido.add(new JScrollPane(tabelaPedido), BorderLayout.CENTER);
        painelPedido.add(painelSulPedido, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, painelCardapio, painelPedido);
        splitPane.setResizeWeight(0.5);
        splitPane.setDividerLocation(250);

        add(painelTopo, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);

        atualizarPedido();
    }

    private void atualizarPedido() {
        modeloPedido.setRowCount(0);
        for (ItemPedido ip : pedido.getItens()) {
            modeloPedido.addRow(new Object[]{
                    ip.getItem().getNome(),
                    ip.getQuantidade(),
                    String.format("%.2f", ip.calcularSubtotal())
            });
        }
        labelTotal.setText("Total: R$ " + String.format("%.2f", pedido.calcularTotal()));
    }
}
