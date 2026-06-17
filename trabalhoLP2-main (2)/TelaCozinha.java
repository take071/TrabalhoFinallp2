import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TelaCozinha extends JFrame {

    private DefaultTableModel modeloTabela;
    private JTable tabela;
    private ArrayList<Pedido> pedidosExibidos;

    public TelaCozinha() {
        setTitle("Cozinha - Pedidos Abertos");
        setSize(620, 420);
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

        modeloTabela = new DefaultTableModel(new Object[]{"Mesa", "Cliente", "Itens", "Total", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        JScrollPane scrollTabela = new JScrollPane(tabela);

        JButton botaoEntregar = new JButton("Entregar Pedido");
        JButton botaoAtualizar = new JButton("Atualizar");
        JPanel painelInferior = new JPanel(new FlowLayout());
        painelInferior.add(botaoEntregar);
        painelInferior.add(botaoAtualizar);

        botaoEntregar.addActionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um pedido na tabela.");
                return;
            }
            Pedido pedido = pedidosExibidos.get(linha);
            pedido.entregar();
            JOptionPane.showMessageDialog(this, "Pedido da mesa " + pedido.getMesa().getNumero() + " marcado como entregue.");
            atualizarTabela();
        });

        botaoAtualizar.addActionListener(e -> atualizarTabela());

        add(painelTopo, BorderLayout.NORTH);
        add(scrollTabela, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);

        atualizarTabela();
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        pedidosExibidos = new ArrayList<>();
        for (Pedido p : TelaPrincipal.listaPedidos) {
            if (p.getStatus()) {
                pedidosExibidos.add(p);
                StringBuilder itensTexto = new StringBuilder();
                for (ItemPedido i : p.getItens()) {
                    itensTexto.append(i.getItem().getNome()).append(" x").append(i.getQuantidade()).append("; ");
                }
                modeloTabela.addRow(new Object[]{
                        p.getMesa().getNumero(),
                        p.getCliente().getNome(),
                        itensTexto.toString(),
                        String.format("%.2f", p.calcularTotal()),
                        p.isEntregue() ? "Entregue" : "Aguardando"
                });
            }
        }
    }
}
