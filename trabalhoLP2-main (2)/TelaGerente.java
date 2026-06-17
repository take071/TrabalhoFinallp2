import javax.swing.*;
import java.awt.*;

public class TelaGerente extends JFrame {

    public TelaGerente() {
        setTitle("Area do Gerente");
        setSize(400, 280);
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

        JPanel painelCentro = new JPanel(new GridLayout(2, 1, 10, 10));
        painelCentro.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JButton botaoCardapio = new JButton("Gerenciar Cardapio");
        JButton botaoClientes = new JButton("Gerenciar Clientes");

        botaoCardapio.addActionListener(e -> {
            dispose();
            new TelaCadastroItemCardapio().setVisible(true);
        });

        botaoClientes.addActionListener(e -> {
            dispose();
            new CadastroCliente().setVisible(true);
        });

        painelCentro.add(botaoCardapio);
        painelCentro.add(botaoClientes);

        add(painelTopo, BorderLayout.NORTH);
        add(painelCentro, BorderLayout.CENTER);
    }
}
