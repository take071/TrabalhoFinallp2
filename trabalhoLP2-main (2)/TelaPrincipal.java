import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TelaPrincipal extends JFrame {

    public static ArrayList<Cliente> listaClientes = new ArrayList<>();
    public static ArrayList<Mesa> listaMesas = criarMesas();
    public static ArrayList<Pedido> listaPedidos = new ArrayList<>();
    public static Cardapio cardapio = criarCardapio();

    private static ArrayList<Mesa> criarMesas() {
        ArrayList<Mesa> mesas = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            mesas.add(new Mesa(i));
        }
        return mesas;
    }

    private static Cardapio criarCardapio() {
        Cardapio c = new Cardapio();
        c.adicionarItem(new Comida("X-Burger", 18.50, "Hamburguer com queijo e salada"));
        c.adicionarItem(new Comida("Batata Frita", 12.00, "Porcao de batata frita"));
        c.adicionarItem(new Bebida("Coca-Cola", 6.00, "Coca-Cola Company", "350ml"));
        c.adicionarItem(new Bebida("Suco de Laranja", 7.50, "Natural", "300ml"));
        return c;
    }

    public static Pedido buscarPedidoAbertoPorCliente(Cliente cliente) {
        for (Pedido p : listaPedidos) {
            if (p.getCliente() == cliente && p.getStatus()) {
                return p;
            }
        }
        return null;
    }

    public static Mesa buscarMesaLivre() {
        for (Mesa m : listaMesas) {
            if (m.getStatus().equals(StatusMesa.LIVRE)) {
                return m;
            }
        }
        return null;
    }

    public TelaPrincipal() {
        setTitle("Sistema - Tela Principal");
        setSize(400, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(4, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JButton botaoCadastroCliente = new JButton("CadastroCliente");
        JButton botaoLogin = new JButton("Login");
        JButton botaoGerente = new JButton("Gerente");
        JButton botaoCozinha = new JButton("Cozinha");

        botaoCadastroCliente.addActionListener(e -> {
            dispose();
            new CadastroCliente().setVisible(true);
        });

        botaoLogin.addActionListener(e -> {
            dispose();
            new Login().setVisible(true);
        });

        botaoGerente.addActionListener(e -> {
            dispose();
            new TelaGerente().setVisible(true);
        });

        botaoCozinha.addActionListener(e -> {
            dispose();
            new TelaCozinha().setVisible(true);
        });

        painel.add(botaoCadastroCliente);
        painel.add(botaoLogin);
        painel.add(botaoGerente);
        painel.add(botaoCozinha);

        add(painel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}
