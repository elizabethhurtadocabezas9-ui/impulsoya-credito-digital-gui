import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VentanasImpulsoYa {

    private static final Color VERDE = Color.decode("#145A32");
    private static final Color DORADO = Color.decode("#D4AC0D");
    private static final Color FONDO = Color.decode("#F8F9F9");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> abrirVentanaLogin());
    }

    public static void abrirVentanaLogin() {
        JFrame login = new JFrame("ImpulsoYa Crédito Digital S.A.S. - Login");
        login.setSize(420, 320);
        login.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        login.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 1, 8, 8));
        panel.setBackground(FONDO);
        panel.setBorder(new EmptyBorder(20, 25, 20, 25));

        JLabel titulo = new JLabel("ImpulsoYa Crédito Digital S.A.S.", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 16));
        titulo.setForeground(VERDE);

        JTextField txtUsuario = new JTextField();
        txtUsuario.setBorder(BorderFactory.createTitledBorder("Usuario (Admin1)"));

        JPasswordField txtClave = new JPasswordField();
        txtClave.setBorder(BorderFactory.createTitledBorder("Contraseña (Empresa1)"));

        JLabel lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);

        JButton btnEntrar = new JButton("Abrir Ventana Principal");
        btnEntrar.setBackground(VERDE);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(new Font("SansSerif", Font.BOLD, 13));

        btnEntrar.addActionListener(e -> {
            String u = txtUsuario.getText().trim();
            String p = new String(txtClave.getPassword()).trim();
            if (u.equals("Admin1") && p.equals("Empresa1")) {
                abrirVentanaPrincipal();
                login.dispose();
            } else {
                lblMensaje.setText("Usuario o contraseña incorrectos");
            }
        });

        panel.add(titulo);
        panel.add(txtUsuario);
        panel.add(txtClave);
        panel.add(lblMensaje);
        panel.add(btnEntrar);

        login.add(panel);
        login.setVisible(true);
    }

    public static void abrirVentanaPrincipal() {
        JFrame principal = new JFrame("ImpulsoYa Crédito Digital S.A.S. - Ventana Principal");
        principal.setSize(800, 500);
        principal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        principal.setLocationRelativeTo(null);

        JTabbedPane pestanas = new JTabbedPane(JTabbedPane.TOP);

        JPanel pQuienes = new JPanel(new BorderLayout());
        pQuienes.setBackground(FONDO);
        JTextArea info = new JTextArea(
                "ImpulsoYa Crédito Digital S.A.S.\n"
                + "Tu impulso financiero, sin filas ni oficinas físicas.\n\n"
                + "Misión: Préstamos 100 % digitales y ágiles.\n"
                + "Visión: Líderes en inclusión financiera digital."
        );
        info.setEditable(false);
        info.setFont(new Font("SansSerif", Font.PLAIN, 14));
        info.setBorder(new EmptyBorder(20, 20, 20, 20));
        pQuienes.add(info, BorderLayout.CENTER);

        JPanel pSolicitud = new JPanel(new GridLayout(6, 2, 10, 10));
        pSolicitud.setBackground(FONDO);
        pSolicitud.setBorder(new EmptyBorder(20, 25, 20, 25));

        JTextField txtNombre = new JTextField();
        JTextField txtFecha = new JTextField("dd/mm/aaaa");
        JTextField txtProfesion = new JTextField();
        JTextField txtS1 = new JTextField();
        JTextField txtS2 = new JTextField();
        JTextField txtS3 = new JTextField();

        pSolicitud.add(new JLabel("Primer nombre:"));
        pSolicitud.add(txtNombre);
        pSolicitud.add(new JLabel("Fecha de nacimiento:"));
        pSolicitud.add(txtFecha);
        pSolicitud.add(new JLabel("Profesión:"));
        pSolicitud.add(txtProfesion);
        pSolicitud.add(new JLabel("Salario 1 (COP):"));
        pSolicitud.add(txtS1);
        pSolicitud.add(new JLabel("Salario 2 (COP):"));
        pSolicitud.add(txtS2);
        pSolicitud.add(new JLabel("Salario 3 (COP):"));
        pSolicitud.add(txtS3);

        JPanel tabSolicitudContenedor = new JPanel(new BorderLayout());
        tabSolicitudContenedor.add(pSolicitud, BorderLayout.CENTER);

        JButton btnEvaluar = new JButton("Evaluar promedio");
        btnEvaluar.setBackground(DORADO);
        btnEvaluar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnEvaluar.addActionListener(e -> {
            try {
                double prom = (Double.parseDouble(txtS1.getText().trim())
                        + Double.parseDouble(txtS2.getText().trim())
                        + Double.parseDouble(txtS3.getText().trim())) / 3.0;
                String estado = prom > 3000000 ? "APROBADO" : "RECHAZADO";
                JOptionPane.showMessageDialog(principal,
                        "Promedio: $" + String.format("%,.0f", prom) + " COP\nEstado: " + estado);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(principal, "Revisa que los salarios sean números válidos.");
            }
        });
        tabSolicitudContenedor.add(btnEvaluar, BorderLayout.SOUTH);

        JPanel pCerrar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 40));
        JButton btnSalir = new JButton("Cerrar sesión y volver al login");
        btnSalir.addActionListener(e -> {
            abrirVentanaLogin();
            principal.dispose();
        });
        pCerrar.add(btnSalir);

        pestanas.addTab("quienes somos", pQuienes);
        pestanas.addTab("solicitud de préstamo", tabSolicitudContenedor);
        pestanas.addTab("cerrar sesión", pCerrar);

        principal.add(pestanas);
        principal.setVisible(true);
    }
}