import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaCadastroItemCardapio extends JFrame {

    private DefaultTableModel modeloTabela;
    private JTable tabela;
    private JTextField campoNome;
    private JTextField campoPreco;
    private JTextField campoDetalhe1;
    private JTextField campoDetalhe2;
    private JLabel labelDetalhe1;
    private JLabel labelDetalhe2;
    private JComboBox<String> comboTipo;
    private int indiceSelecionado = -1;

    public TelaCadastroItemCardapio() {
        setTitle("Cadastro de Itens do Cardapio");
        setSize(620, 500);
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

        JPanel painelFormulario = new JPanel(new GridLayout(5, 2, 8, 8));
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        comboTipo = new JComboBox<>(new String[]{"Comida", "Bebida"});
        campoNome = new JTextField();
        campoPreco = new JTextField();
        labelDetalhe1 = new JLabel("Descricao:");
        labelDetalhe2 = new JLabel("Volume:");
        campoDetalhe1 = new JTextField();
        campoDetalhe2 = new JTextField();

        comboTipo.addActionListener(e -> atualizarRotulos());

        painelFormulario.add(new JLabel("Tipo:"));
        painelFormulario.add(comboTipo);
        painelFormulario.add(new JLabel("Nome:"));
        painelFormulario.add(campoNome);
        painelFormulario.add(new JLabel("Preco:"));
        painelFormulario.add(campoPreco);
        painelFormulario.add(labelDetalhe1);
        painelFormulario.add(campoDetalhe1);
        painelFormulario.add(labelDetalhe2);
        painelFormulario.add(campoDetalhe2);

        JPanel painelBotoes = new JPanel(new FlowLayout());
        JButton botaoIncluir = new JButton("Incluir");
        JButton botaoAlterar = new JButton("Alterar");
        JButton botaoExcluir = new JButton("Excluir");
        JButton botaoLimpar = new JButton("Limpar");
        painelBotoes.add(botaoIncluir);
        painelBotoes.add(botaoAlterar);
        painelBotoes.add(botaoExcluir);
        painelBotoes.add(botaoLimpar);

        modeloTabela = new DefaultTableModel(new Object[]{"Tipo", "Nome", "Preco", "Detalhe"}, 0) {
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
                ItemCardapio item = TelaPrincipal.cardapio.listarItens().get(linha);
                campoNome.setText(item.getNome());
                campoPreco.setText(String.valueOf(item.getPreco()));
                if (item instanceof Comida) {
                    comboTipo.setSelectedItem("Comida");
                    campoDetalhe1.setText(((Comida) item).getDescricao());
                    campoDetalhe2.setText("");
                } else if (item instanceof Bebida) {
                    comboTipo.setSelectedItem("Bebida");
                    campoDetalhe1.setText(((Bebida) item).getFornecedor());
                    campoDetalhe2.setText(((Bebida) item).getVolume());
                }
            }
        });

        botaoIncluir.addActionListener(e -> {
            String nome = campoNome.getText().trim();
            String precoTexto = campoPreco.getText().trim();

            if (nome.isEmpty() || precoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha nome e preco.");
                return;
            }

            double preco;
            try {
                preco = Double.parseDouble(precoTexto.replace(",", "."));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Preco invalido.");
                return;
            }

            String tipo = (String) comboTipo.getSelectedItem();
            ItemCardapio novoItem;
            if (tipo.equals("Comida")) {
                novoItem = new Comida(nome, preco, campoDetalhe1.getText().trim());
            } else {
                novoItem = new Bebida(nome, preco, campoDetalhe1.getText().trim(), campoDetalhe2.getText().trim());
            }

            TelaPrincipal.cardapio.adicionarItem(novoItem);
            JOptionPane.showMessageDialog(this, "Item incluido com sucesso.");
            limparCampos();
            atualizarTabela();
        });

        botaoAlterar.addActionListener(e -> {
            if (indiceSelecionado < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um item na tabela.");
                return;
            }
            String nome = campoNome.getText().trim();
            String precoTexto = campoPreco.getText().trim();

            if (nome.isEmpty() || precoTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha nome e preco.");
                return;
            }

            double preco;
            try {
                preco = Double.parseDouble(precoTexto.replace(",", "."));
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Preco invalido.");
                return;
            }

            ItemCardapio item = TelaPrincipal.cardapio.listarItens().get(indiceSelecionado);
            item.setNome(nome);
            item.setPreco(preco);
            if (item instanceof Comida) {
                ((Comida) item).setDescricao(campoDetalhe1.getText().trim());
            } else if (item instanceof Bebida) {
                ((Bebida) item).setFornecedor(campoDetalhe1.getText().trim());
                ((Bebida) item).setVolume(campoDetalhe2.getText().trim());
            }

            JOptionPane.showMessageDialog(this, "Item alterado com sucesso.");
            limparCampos();
            atualizarTabela();
        });

        botaoExcluir.addActionListener(e -> {
            if (indiceSelecionado < 0) {
                JOptionPane.showMessageDialog(this, "Selecione um item na tabela.");
                return;
            }
            int confirmacao = JOptionPane.showConfirmDialog(this, "Excluir este item?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirmacao == JOptionPane.YES_OPTION) {
                ItemCardapio item = TelaPrincipal.cardapio.listarItens().get(indiceSelecionado);
                TelaPrincipal.cardapio.removerItem(item);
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

        atualizarRotulos();
        atualizarTabela();
    }

    private void atualizarRotulos() {
        boolean comida = "Comida".equals(comboTipo.getSelectedItem());
        labelDetalhe1.setText(comida ? "Descricao:" : "Fornecedor:");
        labelDetalhe2.setText("Volume:");
        labelDetalhe2.setVisible(!comida);
        campoDetalhe2.setVisible(!comida);
    }

    private void limparCampos() {
        campoNome.setText("");
        campoPreco.setText("");
        campoDetalhe1.setText("");
        campoDetalhe2.setText("");
        indiceSelecionado = -1;
        tabela.clearSelection();
    }

    private void atualizarTabela() {
        modeloTabela.setRowCount(0);
        for (ItemCardapio item : TelaPrincipal.cardapio.listarItens()) {
            modeloTabela.addRow(new Object[]{item.getTipo(), item.getNome(), String.format("%.2f", item.getPreco()), item.getDetalhe()});
        }
    }
}
