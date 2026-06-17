import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    public Login() {
        setTitle("Login");
        setSize(400, 220);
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

        JPanel painelFormulario = new JPanel(new GridLayout(2, 2, 8, 8));
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField campoCpf = new JTextField();

        painelFormulario.add(new JLabel("CPF:"));
        painelFormulario.add(campoCpf);

        JButton botaoEntrar = new JButton("Entrar");
        botaoEntrar.addActionListener(e -> {
            String cpf = campoCpf.getText().trim();
            Cliente clienteEncontrado = null;

            for (Cliente c : TelaPrincipal.listaClientes) {
                if (c.getCpf().equals(cpf)) {
                    clienteEncontrado = c;
                    break;
                }
            }

            if (clienteEncontrado != null) {
                Cliente clienteFinal = clienteEncontrado;
                dispose();
                new TelaUsuario(clienteFinal).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Cliente nao encontrado.");
            }
        });

        painelFormulario.add(new JLabel());
        painelFormulario.add(botaoEntrar);

        add(painelTopo, BorderLayout.NORTH);
        add(painelFormulario, BorderLayout.CENTER);
    }
}
