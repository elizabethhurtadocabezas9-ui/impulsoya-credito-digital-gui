package vista;

import java.awt.*;
import java.net.URI;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import logica.GestorCreditos;

public class VentanaPrincipal extends JFrame {
    private final GestorCreditos gestor;
    private JTabbedPane pestanas;

    // Componentes de Solicitud de préstamo
    private JTextField txtNombre;
    private JTextField txtFechaNac;
    private JTextField txtProfesion;
    private JTextField txtSal1, txtSal2, txtSal3;
    private JLabel lblResultadoEstado;
    private DefaultTableModel modeloTabla;

    // Temporizadores activos (RF-07 los detiene al cerrar sesión)
    private Timer timerParpadeoVerde;
    private Timer timerVideoDemo;
    private boolean estadoParpadeo = false;
    private int pasoVideo = 0;

    // Reemplaza por el enlace de tu video corporativo en YouTube
    private static final String URL_YOUTUBE = "https://www.youtube.com/watch?v=dQw4w9WgXcQ";

    public VentanaPrincipal(GestorCreditos gestor) {
        this.gestor = gestor;
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("ImpulsoYa Crédito Digital S.A.S. - Plataforma Principal");
        setSize(940, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout());

        // Barra superior con logos y eslogan (RI-01)
        JPanel barraSuperior = new JPanel(new BorderLayout());
        barraSuperior.setBackground(VentanaLogin.VERDE_BOSQUE);
        barraSuperior.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel logoIzq = new JLabel(" [IY] ImpulsoYa Crédito Digital S.A.S. ");
        logoIzq.setFont(new Font("SansSerif", Font.BOLD, 18));
        logoIzq.setForeground(VentanaLogin.BLANCO);

        JLabel logoDer = new JLabel("Tu impulso financiero, sin filas ni oficinas físicas.  [100% Digital] ");
        logoDer.setFont(new Font("SansSerif", Font.ITALIC, 13));
        logoDer.setForeground(VentanaLogin.DORADO_AMBAR);

        barraSuperior.add(logoIzq, BorderLayout.WEST);
        barraSuperior.add(logoDer, BorderLayout.EAST);
        add(barraSuperior, BorderLayout.NORTH);

        // Tres pestañas arriba a la izquierda en orden exacto (RF-02 / RI-02)
        pestanas = new JTabbedPane(JTabbedPane.TOP, JTabbedPane.SCROLL_TAB_LAYOUT);
        pestanas.setFont(new Font("SansSerif", Font.BOLD, 13));

        pestanas.addTab("quienes somos", crearPanelQuienesSomos());
        pestanas.addTab("solicitud de préstamo", crearPanelSolicitudPrestamo());
        pestanas.addTab("cerrar sesión", new JPanel());

        pestanas.addChangeListener(e -> {
            if (pestanas.getSelectedIndex() == 2) {
                cerrarSesionLimpio();
            }
        });

        add(pestanas, BorderLayout.CENTER);
    }

    // ==================== PESTAÑA 1: QUIÉNES SOMOS ====================
    private JPanel crearPanelQuienesSomos() {
        JPanel principal = new JPanel(new GridLayout(1, 2, 18, 0));
        principal.setBackground(VentanaLogin.GRIS_PERLA);
        principal.setBorder(new EmptyBorder(20, 20, 20, 20));

        JPanel colIzq = new JPanel();
        colIzq.setLayout(new BoxLayout(colIzq, BoxLayout.Y_AXIS));
        colIzq.setBackground(VentanaLogin.GRIS_PERLA);

        colIzq.add(crearTarjetaInstitucional(
            "Nuestra Misión",
            "Brindar soluciones de crédito 100 % digitales, rápidas y transparentes en Colombia, "
            + "evaluando cada solicitud con criterios objetivos para impulsar las metas personales "
            + "y profesionales de nuestros clientes sin filas ni oficinas físicas."
        ));
        colIzq.add(Box.createRigidArea(new Dimension(0, 14)));

        colIzq.add(crearTarjetaInstitucional(
            "Nuestra Visión",
            "Consolidarnos en los próximos cinco años como la plataforma líder de crédito digital "
            + "en Colombia, reconocida por nuestra innovación tecnológica, cercanía y aporte real "
            + "a la inclusión financiera."
        ));
        colIzq.add(Box.createRigidArea(new Dimension(0, 14)));

        JPanel panelRedes = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        panelRedes.setBackground(VentanaLogin.BLANCO);
        panelRedes.setBorder(BorderFactory.createTitledBorder("Redes sociales oficiales"));
        panelRedes.add(crearBotonRed("Instagram", "https://www.instagram.com"));
        panelRedes.add(crearBotonRed("Facebook", "https://www.facebook.com"));
        panelRedes.add(crearBotonRed("LinkedIn", "https://www.linkedin.com"));
        colIzq.add(panelRedes);

        JPanel colDer = new JPanel(new BorderLayout(0, 10));
        colDer.setBackground(VentanaLogin.BLANCO);
        colDer.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(VentanaLogin.VERDE_BOSQUE, 2),
            new EmptyBorder(14, 14, 14, 14)
        ));

        JLabel lblTituloVideo = new JLabel("Video Corporativo - ImpulsoYa Crédito Digital S.A.S.", SwingConstants.CENTER);
        lblTituloVideo.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTituloVideo.setForeground(VentanaLogin.VERDE_BOSQUE);
        colDer.add(lblTituloVideo, BorderLayout.NORTH);

        JPanel pantallaVideo = new JPanel(new BorderLayout());
        pantallaVideo.setBackground(new Color(20, 28, 24));
        pantallaVideo.setBorder(BorderFactory.createLineBorder(VentanaLogin.DORADO_AMBAR, 2));

        JLabel lblContenidoVideo = new JLabel(
            "<html><div style='text-align:center; color:white; padding:16px;'>"
            + "<h2 style='color:#D4AC0D;'>▶ ImpulsoYa Crédito Digital S.A.S.</h2>"
            + "<p>\"Tu impulso financiero, sin filas ni oficinas físicas.\"</p><br>"
            + "<p style='color:#CCCCCC;'>Presiona <b>Reproducir aquí</b> para ver la presentación en ventana<br>"
            + "o <b>Abrir en YouTube</b> para ver el video completo.</p>"
            + "</div></html>",
            SwingConstants.CENTER
        );
        pantallaVideo.add(lblContenidoVideo, BorderLayout.CENTER);
        colDer.add(pantallaVideo, BorderLayout.CENTER);

        String[] escenasVideo = {
            "▶ [00:05] Bienvenidos a ImpulsoYa Crédito Digital S.A.S. — 100 % en línea, sin filas.",
            "▶ [00:15] Misión: Créditos rápidos y transparentes evaluados con tus últimos 3 salarios.",
            "▶ [00:30] Visión: Inclusión financiera digital para toda Colombia.",
            "▶ [00:45] ¡Solicita tu estudio hoy! Tu impulso financiero, sin filas ni oficinas físicas."
        };

        JPanel controlesVideo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        controlesVideo.setBackground(VentanaLogin.BLANCO);

        JButton btnPlayInterno = VentanaLogin.crearBotonHover("▶ Reproducir aquí", VentanaLogin.VERDE_BOSQUE, VentanaLogin.DORADO_AMBAR);
        btnPlayInterno.addActionListener(e -> {
            if (timerVideoDemo != null && timerVideoDemo.isRunning()) {
                timerVideoDemo.stop();
                btnPlayInterno.setText("▶ Reproducir aquí");
                return;
            }
            btnPlayInterno.setText("⏸ Pausar video");
            pasoVideo = 0;
            timerVideoDemo = new Timer(1800, ev -> {
                lblContenidoVideo.setText(
                    "<html><div style='text-align:center; color:white; padding:18px;'>"
                    + "<h3 style='color:#D4AC0D;'>REPRODUCIENDO VIDEO CORPORATIVO</h3><br>"
                    + "<p style='font-size:13px;'>" + escenasVideo[pasoVideo % escenasVideo.length] + "</p>"
                    + "</div></html>"
                );
                pasoVideo++;
            });
            timerVideoDemo.start();
        });

        JButton btnYoutube = VentanaLogin.crearBotonHover("Abrir en YouTube", new Color(180, 30, 30), VentanaLogin.DORADO_AMBAR);
        btnYoutube.addActionListener(e -> abrirEnlaceNavegador(URL_YOUTUBE));

        controlesVideo.add(btnPlayInterno);
        controlesVideo.add(btnYoutube);
        colDer.add(controlesVideo, BorderLayout.SOUTH);

        principal.add(colIzq);
        principal.add(colDer);
        return principal;
    }

    private JPanel crearTarjetaInstitucional(String titulo, String texto) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(VentanaLogin.BLANCO);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 215, 212), 1),
            new EmptyBorder(12, 14, 12, 14)
        ));

        JLabel lblTit = new JLabel(titulo);
        lblTit.setFont(new Font("SansSerif", Font.BOLD, 15));
        lblTit.setForeground(VentanaLogin.VERDE_BOSQUE);

        JTextArea area = new JTextArea(texto);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setBackground(VentanaLogin.BLANCO);

        card.add(lblTit, BorderLayout.NORTH);
        card.add(area, BorderLayout.CENTER);
        return card;
    }

    private JButton crearBotonRed(String nombre, String url) {
        JButton b = new JButton(nombre);
        b.setBackground(VentanaLogin.GRIS_PERLA);
        b.setForeground(VentanaLogin.VERDE_BOSQUE);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.addActionListener(e -> abrirEnlaceNavegador(url));
        return b;
    }

    private void abrirEnlaceNavegador(String url) {
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enlace: " + url);
        }
    }

    // ==================== PESTAÑA 2: SOLICITUD DE PRÉSTAMO ====================
    private JPanel crearPanelSolicitudPrestamo() {
        JPanel panel = new JPanel(new BorderLayout(14, 14));
        panel.setBackground(VentanaLogin.GRIS_PERLA);
        panel.setBorder(new EmptyBorder(16, 20, 16, 20));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(VentanaLogin.BLANCO);
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 215, 212)),
            new EmptyBorder(14, 16, 14, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Primer nombre:"), gbc);
        gbc.gridx = 1;
        txtNombre = new JTextField(14);
        form.add(txtNombre, gbc);

        gbc.gridx = 2;
        form.add(new JLabel("Fecha de nacimiento:"), gbc);
        gbc.gridx = 3;
        JPanel panelFecha = new JPanel(new BorderLayout(4, 0));
        panelFecha.setBackground(VentanaLogin.BLANCO);
        txtFechaNac = new JTextField(10);
        txtFechaNac.setEditable(false);
        txtFechaNac.setBackground(Color.WHITE);
        JButton btnCalendario = new JButton("📅 Elegir");
        btnCalendario.setBackground(VentanaLogin.DORADO_AMBAR);
        btnCalendario.setFont(new Font("SansSerif", Font.BOLD, 12));
        btnCalendario.addActionListener(e -> abrirSelectorCalendario());
        panelFecha.add(txtFechaNac, BorderLayout.CENTER);
        panelFecha.add(btnCalendario, BorderLayout.EAST);
        form.add(panelFecha, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Profesión:"), gbc);
        gbc.gridx = 1;
        txtProfesion = new JTextField(14);
        form.add(txtProfesion, gbc);

        gbc.gridx = 2;
        form.add(new JLabel("Salario 1 (COP):"), gbc);
        gbc.gridx = 3;
        txtSal1 = new JTextField(12);
        form.add(txtSal1, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Salario 2 (COP):"), gbc);
        gbc.gridx = 1;
        txtSal2 = new JTextField(14);
        form.add(txtSal2, gbc);

        gbc.gridx = 2;
        form.add(new JLabel("Salario 3 (COP):"), gbc);
        gbc.gridx = 3;
        txtSal3 = new JTextField(12);
        form.add(txtSal3, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JButton btnEvaluar = VentanaLogin.crearBotonHover("Evaluar y Guardar Solicitud",
                VentanaLogin.VERDE_BOSQUE, VentanaLogin.DORADO_AMBAR);
        btnEvaluar.addActionListener(e -> procesarSolicitud());
        form.add(btnEvaluar, gbc);

        gbc.gridx = 2; gbc.gridwidth = 2;
        lblResultadoEstado = new JLabel("Estado del estudio: Pendiente", SwingConstants.CENTER);
        lblResultadoEstado.setOpaque(true);
        lblResultadoEstado.setBackground(VentanaLogin.GRIS_PERLA);
        lblResultadoEstado.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblResultadoEstado.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblResultadoEstado.setPreferredSize(new Dimension(260, 36));
        form.add(lblResultadoEstado, gbc);

        panel.add(form, BorderLayout.NORTH);

        String[] columnas = {"Índice", "Primer Nombre", "Fecha Nacimiento", "Profesión", "Promedio Salarial (COP)"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setRowHeight(24);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        return panel;
    }

    private void abrirSelectorCalendario() {
        JDialog dialogo = new JDialog(this, "Seleccionar fecha de nacimiento", true);
        dialogo.setSize(340, 310);
        dialogo.setLocationRelativeTo(this);
        dialogo.setLayout(new BorderLayout(8, 8));

        final YearMonth[] mesActual = {YearMonth.of(2000, 1)};

        JPanel barraMes = new JPanel(new BorderLayout());
        barraMes.setBackground(VentanaLogin.VERDE_BOSQUE);
        barraMes.setBorder(new EmptyBorder(6, 10, 6, 10));

        JButton btnPrev = new JButton("<");
        JButton btnNext = new JButton(">");
        JComboBox<Integer> cbAnio = new JComboBox<>();
        for (int a = 1950; a <= LocalDate.now().getYear(); a++) cbAnio.addItem(a);
        cbAnio.setSelectedItem(2000);

        JLabel lblMes = new JLabel("", SwingConstants.CENTER);
        lblMes.setForeground(Color.WHITE);
        lblMes.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel centroBarra = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        centroBarra.setOpaque(false);
        centroBarra.add(lblMes);
        centroBarra.add(cbAnio);

        barraMes.add(btnPrev, BorderLayout.WEST);
        barraMes.add(centroBarra, BorderLayout.CENTER);
        barraMes.add(btnNext, BorderLayout.EAST);

        JPanel gridDias = new JPanel(new GridLayout(0, 7, 3, 3));
        gridDias.setBorder(new EmptyBorder(8, 8, 8, 8));

        Runnable actualizarCalendario = () -> {
            gridDias.removeAll();
            String[] diasSemana = {"Lu", "Ma", "Mi", "Ju", "Vi", "Sá", "Do"};
            for (String d : diasSemana) {
                JLabel lbl = new JLabel(d, SwingConstants.CENTER);
                lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
                gridDias.add(lbl);
            }

            lblMes.setText(mesActual[0].getMonth().toString());
            LocalDate primero = mesActual[0].atDay(1);
            int diaSemanaInicio = primero.getDayOfWeek().getValue();
            for (int i = 1; i < diaSemanaInicio; i++) {
                gridDias.add(new JLabel(""));
            }

            int totalDias = mesActual[0].lengthOfMonth();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            for (int dia = 1; dia <= totalDias; dia++) {
                final int d = dia;
                JButton btnDia = new JButton(String.valueOf(dia));
                btnDia.setMargin(new Insets(2, 2, 2, 2));
                btnDia.addActionListener(ev -> {
                    LocalDate elegida = mesActual[0].atDay(d);
                    txtFechaNac.setText(elegida.format(fmt));
                    dialogo.dispose();
                });
                gridDias.add(btnDia);
            }
            gridDias.revalidate();
            gridDias.repaint();
        };

        btnPrev.addActionListener(e -> {
            mesActual[0] = mesActual[0].minusMonths(1);
            cbAnio.setSelectedItem(mesActual[0].getYear());
            actualizarCalendario.run();
        });
        btnNext.addActionListener(e -> {
            mesActual[0] = mesActual[0].plusMonths(1);
            cbAnio.setSelectedItem(mesActual[0].getYear());
            actualizarCalendario.run();
        });
        cbAnio.addActionListener(e -> {
            Integer anioSel = (Integer) cbAnio.getSelectedItem();
            if (anioSel != null) {
                mesActual[0] = YearMonth.of(anioSel, mesActual[0].getMonthValue());
                actualizarCalendario.run();
            }
        });

        actualizarCalendario.run();
        dialogo.add(barraMes, BorderLayout.NORTH);
        dialogo.add(gridDias, BorderLayout.CENTER);
        dialogo.setVisible(true);
    }

    private void procesarSolicitud() {
        String nombre = txtNombre.getText().trim();
        String fecha = txtFechaNac.getText().trim();
        String profesion = txtProfesion.getText().trim();

        if (nombre.isEmpty() || fecha.isEmpty() || profesion.isEmpty()
                || txtSal1.getText().trim().isEmpty()
                || txtSal2.getText().trim().isEmpty()
                || txtSal3.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.",
                    "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double s1, s2, s3;
        try {
            s1 = Double.parseDouble(txtSal1.getText().trim());
            s2 = Double.parseDouble(txtSal2.getText().trim());
            s3 = Double.parseDouble(txtSal3.getText().trim());
            if (s1 <= 0 || s2 <= 0 || s3 <= 0) {
                JOptionPane.showMessageDialog(this, "Los salarios deben ser mayores a cero en COP.",
                        "Valor inválido", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese solo valores numéricos válidos para los salarios.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        double promedio = gestor.calcularPromedio(s1, s2, s3);
        boolean aprobado = gestor.evaluarAprobacion(promedio);
        NumberFormat formatoCOP = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));

        if (timerParpadeoVerde != null && timerParpadeoVerde.isRunning()) {
            timerParpadeoVerde.stop();
        }

        if (aprobado) {
            lblResultadoEstado.setText("APROBADO - Promedio: " + formatoCOP.format(promedio));
            lblResultadoEstado.setForeground(Color.WHITE);
            timerParpadeoVerde = new Timer(450, e -> {
                estadoParpadeo = !estadoParpadeo;
                lblResultadoEstado.setBackground(estadoParpadeo ? new Color(25, 160, 70) : VentanaLogin.VERDE_BOSQUE);
            });
            timerParpadeoVerde.start();
        } else {
            lblResultadoEstado.setText("RECHAZADO - Promedio: " + formatoCOP.format(promedio));
            lblResultadoEstado.setBackground(new Color(200, 50, 40));
            lblResultadoEstado.setForeground(Color.WHITE);
        }

        if (gestor.registrarEnVectores(nombre, fecha, profesion, promedio)) {
            int idx = gestor.getTotalRegistros() - 1;
            modeloTabla.addRow(new Object[]{
                idx,
                gestor.getNombre(idx),
                gestor.getFechaNacimiento(idx),
                gestor.getProfesion(idx),
                formatoCOP.format(gestor.getPromedioSalarial(idx))
            });
        }
    }

    // ==================== PESTAÑA 3: CERRAR SESIÓN LIMPIO (RF-07) ====================
    private void cerrarSesionLimpio() {
        if (timerParpadeoVerde != null) timerParpadeoVerde.stop();
        if (timerVideoDemo != null) timerVideoDemo.stop();
        new VentanaLogin().setVisible(true);
        this.dispose();
    }
}
