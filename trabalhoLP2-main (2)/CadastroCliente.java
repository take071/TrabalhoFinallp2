import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CadastroCliente extends JFrame {

    private DefaultTableModel modeloTabela;
    private JTable tabela;
    private JTextField campoNome;
    private JTextField campoCpf;
    private JTextField campoEmail;
    private int indiceSelecionado = -1;

    public CadastroCliente() {
        setTitle("Cadastro de Cliente");
        setSize(560, 480);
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

        JPanel painelFormulario = new JPanel(new GridLayout(3, 2, 8, 8));
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        campoNome = new JTextField();
        campoCpf = new JTextField();
        campoEmail = new JTextField();

        painelFormulario.add(new JLabel("Nome:"));
        painelFormulario.add(campoNome);
        painelFormulario.add(new JLabel("CPF:"));
        painelFormulario.add(campoCpf);
        painelFormulario.add(new JLabel("Email:"));
        painelFormulario.add(campoEmail);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton botaoCadastrar = new JButton("Cadastrar");
        JButton botaoAlterar = new JButton("Alterar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoLimpar = new JButton("Limpar");
        painelBotoes.add(botaoCadastrar);
        painelBotoes.add(botaoAlterar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoLimpar);

        modeloTabela = new DefaultTableModel(new Object[]{"Nome", "CPF", "Email", "Bonus"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modeloTabela);
        JScrollPane scrollTabela = new JScrollPane(tabela);

        tabela.getSelectionModel().addListSelectionListener(e -> {
            int linha = tabela.getSelectedRow();
            if (linha >= 0) {
                indiceSelecionado = linha;
                campoNome.setText((String) modeloTabela.getValueAt(linha, 0));
                campoCpf.setText((String) modeloTabela.getValueAt(linha, 1));
                campoEmail.setText((String) modeloTabela.getValueAt(linha, 2));
            }
        });

        botaoCadastrar.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            String cpf = campoCpf.getText().trim();
            String email = campoEmail.getText().trim();

            if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
                return;
            }

            for (Cliente c : TelaPrincipal.listaClientes) {
                if (c.getCpf().equals(cpf)) {
                    JOptionPane.showMessageDialog(this, "Ja existe um cliente cadastrado com esse CPF.");
                    return;
                }
            }

            Cliente novoCliente = new Cliente(nome, cpf, email);
            TelaPrincipal.listaClientes.add(novoCliente);
            JOptionPane.showMessageDialog(this, "Cliente cadastrado com sucesso.");
            limparCampos();
            atualizarTabela();
        });

        botaoAlterar.addActionListener(e -> {
            if (indiceSelecionado < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela.");
                return;
            }
            String nome = campoNome.getText().trim();
            String cpf = campoCpf.getText().trim();
            String email = campoEmail.getText().trim();

            if (nome.isEmpty() || cpf.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
                return;
            }

            Cliente cliente = TelaPrincipal.listaClientes.get(indiceSelecionado);
            cliente.setNome(nome);
            cliente.setCpf(cpf);
            cliente.setEmail(email);
            JOptionPane.showMessageDialog(this, "Cliente alterado com sucesso.");
            limparCampos();
            atualizarTabela();
        });

        botaoExcluir.addActionListener(e -> {
            if (indiceSelecionado < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um cliente na tabela.");
                return;
            }
            int confirmacao = JOptionPane.showConfirmDialog(this, "Excluir este cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirmacao == JOptionPane.YES_OPTION) {
                TelaPrincipal.listaClientes.remove(indiceSelecionado);
                limparCampos();
                atualizarTabela();
            }
        });

        botaoLimpar.addActionListener(e -> limparCampos());

        JPanel painelSul = new JPanel(new BorderLayout());
        painelSul.add(painelFormulario, BorderLayout.NORTH);
        painelSul.add(painelBotoes, BorderLayout.SOUTH);

        add(painelTopo, BorderLayout.NORTH);
        add(scrollTabela, BorderLayout.CENTER);
        add(painelSul, BorderLayout.SOUTH);

        atualizarTabela();
    }

    private void limparCampos() {
        campoNome.setText("");
        campoCpf.setText("");
        campoEmail.setText("");
        indiceSelecionado = -1;
        tabela.clearSelection();
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        for (Cliente c : TelaPrincipal.listaClientes) {
            modeloTabela.addRow(new Object[]{c.getNome(), c.getCpf(), c.getEmail(), String.format("%.2f", c.getBonus())});
        }
    }
}
