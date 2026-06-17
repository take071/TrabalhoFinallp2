import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TelaCardapio extends JFrame {

    public TelaCardapio(Cliente cliente) {
        setTitle("Cardapio");
        setSize(400, 350);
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

        ArrayList<ItemCardapio> itens = TelaPrincipal.cardapio.listarItens();
        DefaultListModel<String> modelo = new DefaultListModel<>();
        for (ItemCardapio item : itens) {
            modelo.addElement(item.getNome() + " - R$ " + String.format("%.2f", item.getPreco()));
        }

        JList<String> listaItens = new JList<>(modelo);
        JScrollPane scroll = new JScrollPane(listaItens);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }
}
