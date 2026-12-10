package vista;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import logica.GestorCreditos;

public class VentanaLogin extends JFrame {
    // Colores institucionales ImpulsoYa (RI-01)
    public static final Color VERDE_BOSQUE = new Color(0x14, 0x5A, 0x32);
    public static final Color DORADO_AMBAR = new Color(0xD4, 0xAC, 0x0D);
    public static final Color BLANCO = Color.WHITE;
    public static final Color GRIS_PERLA = new Color(0xF8, 0xF9, 0xF9);

    private final GestorCreditos gestor;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;
    private JLabel lblAlerta;

    public VentanaLogin() {
        this.gestor = new GestorCreditos();
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("ImpulsoYa Crédito Digital S.A.S. - Inicio de Sesión");
        setSize(460, 410);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicializarComponentes() {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(GRIS_PERLA);

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(VERDE_BOSQUE);
        header.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel lblMarca = new JLabel("ImpulsoYa Crédito Digital S.A.S.");
        lblMarca.setFont(new Font("SansSerif", Font.BOLD, 19));
        lblMarca.setForeground(BLANCO);
        lblMarca.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblEslogan = new JLabel("\"Tu impulso financiero, sin filas ni oficinas físicas.\"");
        lblEslogan.setFont(new Font("SansSerif", Font.ITALIC, 12));
        lblEslogan.setForeground(DORADO_AMBAR);
        lblEslogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(lblMarca);
        header.add(Box.createRigidArea(new Dimension(0, 6)));
        header.add(lblEslogan);
        contenedor.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(GRIS_PERLA);
        form.setBorder(new EmptyBorder(20, 35, 20, 35));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.gridx = 0;

        gbc.gridy = 0;
        JLabel lblUser = new JLabel("Usuario:");
        lblUser.setFont(new Font("SansSerif", Font.BOLD, 13));
        form.add(lblUser, gbc);

        gbc.gridy = 1;
        txtUsuario = new JTextField(20);
        txtUsuario.setPreferredSize(new Dimension(280, 34));
        form.add(txtUsuario, gbc);

        gbc.gridy = 2;
        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("SansSerif", Font.BOLD, 13));
        form.add(lblPass, gbc);

        gbc.gridy = 3;
        txtContrasena = new JPasswordField(20);
        txtContrasena.setPreferredSize(new Dimension(280, 34));
        form.add(txtContrasena, gbc);

        gbc.gridy = 4;
        lblAlerta = new JLabel(" ", SwingConstants.CENTER);
        lblAlerta.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblAlerta.setForeground(new Color(180, 30, 30));
        form.add(lblAlerta, gbc);

        gbc.gridy = 5;
        JButton btnIngresar = crearBotonHover("Iniciar sesión", VERDE_BOSQUE, DORADO_AMBAR);
        btnIngresar.addActionListener(e -> intentarLogin());
        form.add(btnIngresar, gbc);

        contenedor.add(form, BorderLayout.CENTER);
        add(contenedor);
    }

    private void intentarLogin() {
        String usuario = txtUsuario.getText().trim();
        String pass = new String(txtContrasena.getPassword()).trim();

        if (usuario.isEmpty() || pass.isEmpty()) {
            lblAlerta.setText("Alerta: Todos los campos son obligatorios.");
            JOptionPane.showMessageDialog(this, "Por favor ingrese usuario y contraseña.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (gestor.validarCredenciales(usuario, pass)) {
            lblAlerta.setText(" ");
            VentanaPrincipal principal = new VentanaPrincipal(gestor);
            principal.setVisible(true);
            this.dispose();
        } else {
            lblAlerta.setText("Alerta: Usuario o contraseña incorrectos.");
            JOptionPane.showMessageDialog(this, "Credenciales inválidas. Verifique sus datos.",
                    "Acceso denegado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static JButton crearBotonHover(String texto, Color normal, Color hover) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setBackground(normal);
        btn.setForeground(BLANCO);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(180, 36));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(hover);
                btn.setForeground(Color.BLACK);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(normal);
                btn.setForeground(BLANCO);
            }
        });
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaLogin().setVisible(true));
    }
}
