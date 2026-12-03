
package vista;

import java.awt.*;
import java.awt.event.*;
import java.util.function.Supplier;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class MenuPrincipal extends JFrame {

    private static final Color TEXTO =
            new Color(48, 57, 73);

    private static final Color SECUNDARIO =
            new Color(108, 120, 137);

    public MenuPrincipal() {

        setTitle("Sistema Academico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel principal = new JPanel(
                new BorderLayout(0, 25)) {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setPaint(new GradientPaint(
                        0, 0, new Color(249, 250, 255),
                        0, getHeight(),
                        new Color(238, 246, 250)));

                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };

        principal.setBorder(
                new EmptyBorder(30, 45, 24, 45));

        // ENCABEZADO

        JPanel encabezado = new JPanel(
                new BorderLayout(20, 0));

        encabezado.setOpaque(false);

        JLabel titulo = new JLabel("Sistema Academico");
        titulo.setFont(new Font(
                "SansSerif", Font.BOLD, 32));
        titulo.setForeground(TEXTO);

        JLabel subtitulo = new JLabel(
                "Panel de administracion academica");

        subtitulo.setFont(new Font(
                "SansSerif", Font.PLAIN, 16));

        subtitulo.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(
                new GridLayout(2, 1, 0, 4));

        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);

        JPanel logo = new JPanel(new GridBagLayout()) {

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(new Color(211, 227, 249));

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(),
                        22, 22);

                g2.dispose();
            }
        };

        logo.setOpaque(false);
        logo.setPreferredSize(new Dimension(76, 76));

        JLabel iniciales = new JLabel("SA");

        iniciales.setFont(new Font(
                "SansSerif", Font.BOLD, 26));

        iniciales.setForeground(
                new Color(65, 98, 156));

        logo.add(iniciales);

        JPanel identidad = new JPanel(
                new BorderLayout(20, 0));

        identidad.setOpaque(false);
        identidad.add(logo, BorderLayout.WEST);
        identidad.add(textos, BorderLayout.CENTER);

        JLabel etiqueta = new JLabel(
                "PROYECTO FINAL  |  BASE DE DATOS");

        etiqueta.setFont(new Font(
                "SansSerif", Font.BOLD, 13));

        etiqueta.setForeground(SECUNDARIO);

        encabezado.add(identidad, BorderLayout.WEST);
        encabezado.add(etiqueta, BorderLayout.EAST);

        // MODULOS

        JLabel tituloModulos = new JLabel(
                "Modulos del sistema");

        tituloModulos.setFont(new Font(
                "SansSerif", Font.BOLD, 24));

        tituloModulos.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Selecciona el modulo que deseas utilizar.");

        descripcion.setFont(new Font(
                "SansSerif", Font.PLAIN, 15));

        descripcion.setForeground(SECUNDARIO);

        JPanel cabeceraModulos = new JPanel(
                new GridLayout(2, 1, 0, 5));

        cabeceraModulos.setOpaque(false);
        cabeceraModulos.add(tituloModulos);
        cabeceraModulos.add(descripcion);

        JPanel tarjetas = new JPanel(
                new GridLayout(3, 2, 22, 22));

        tarjetas.setOpaque(false);

        Tarjeta estudiantes = new Tarjeta(
                "01", "Estudiantes",
                "Registro y administracion",
                new Color(220, 240, 232),
                new Color(68, 130, 107));

        Tarjeta asignaturas = new Tarjeta(
                "02", "Asignaturas",
                "Gestion de materias",
                new Color(235, 228, 250),
                new Color(120, 93, 165));

        Tarjeta horarios = new Tarjeta(
                "03", "Horarios de grupos",
                "Organizacion de horarios",
                new Color(252, 234, 219),
                new Color(174, 113, 77));

        Tarjeta inscripciones = new Tarjeta(
                "04", "Inscripciones",
                "Seleccion y retiro de grupos",
                new Color(222, 237, 252),
                new Color(71, 118, 174));

        Tarjeta cuadriculado = new Tarjeta(
                "05", "Horario cuadriculado",
                "Consulta del horario",
                new Color(249, 229, 238),
                new Color(171, 91, 127));

        Tarjeta informes = new Tarjeta(
                "06", "Informe de inscripcion",
                "Resumen academico",
                new Color(255, 242, 213),
                new Color(160, 122, 57));

        tarjetas.add(estudiantes);
        tarjetas.add(asignaturas);
        tarjetas.add(horarios);
        tarjetas.add(inscripciones);
        tarjetas.add(cuadriculado);
        tarjetas.add(informes);

        JPanel centro = new JPanel(
                new BorderLayout(0, 22));

        centro.setOpaque(false);

        centro.add(cabeceraModulos, BorderLayout.NORTH);
        centro.add(tarjetas, BorderLayout.CENTER);

        JLabel pie = new JLabel(
                "Sistema Academico - Proyecto Final",
                SwingConstants.CENTER);

        pie.setFont(new Font(
                "SansSerif", Font.PLAIN, 13));

        pie.setForeground(SECUNDARIO);

        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(centro, BorderLayout.CENTER);
        principal.add(pie, BorderLayout.SOUTH);

        setContentPane(principal);

        // VENTANAS MODALES

        estudiantes.addActionListener(e ->
                abrirModulo(VentanaEstudiantes::new));

        asignaturas.addActionListener(e ->
                abrirModulo(VentanaAsignaturas::new));

        horarios.addActionListener(e ->
                abrirModulo(VentanaHorarios::new));

        inscripciones.addActionListener(e ->
                abrirModulo(VentanaInscripciones::new));

        cuadriculado.addActionListener(e ->
                abrirModulo(VentanaHorarioCuadriculado::new));

        informes.addActionListener(e ->
                abrirModulo(VentanaInformeInscripcion::new));
    }

    private void abrirModulo(Supplier<JFrame> creador) {

        JFrame ventana = null;

        try {

            ventana = creador.get();

            JDialog dialogo = new JDialog(
                    this,
                    ventana.getTitle(),
                    Dialog.ModalityType.APPLICATION_MODAL);

            // Trasladar la interfaz existente al dialogo.
            Container contenido = ventana.getContentPane();

            ventana.setContentPane(new JPanel());
            dialogo.setContentPane(contenido);

            // Maximizar utilizando el espacio disponible.
            Rectangle pantalla = GraphicsEnvironment
                    .getLocalGraphicsEnvironment()
                    .getMaximumWindowBounds();

            dialogo.setBounds(pantalla);

            dialogo.setDefaultCloseOperation(
                    JDialog.DISPOSE_ON_CLOSE);

            dialogo.setResizable(false);
            dialogo.setVisible(true);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo abrir el modulo:\n"
                    + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);

        } finally {

            if (ventana != null) {
                ventana.dispose();
            }
        }
    }

    private static class Tarjeta extends JButton {

        private final String numero;
        private final String nombre;
        private final String detalle;
        private final Color fondo;
        private final Color acento;

        private boolean encima = false;

        public Tarjeta(
                String numero,
                String nombre,
                String detalle,
                Color fondo,
                Color acento) {

            this.numero = numero;
            this.nombre = nombre;
            this.detalle = detalle;
            this.fondo = fondo;
            this.acento = acento;

            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);

            setCursor(Cursor.getPredefinedCursor(
                    Cursor.HAND_CURSOR));

            getAccessibleContext()
                    .setAccessibleName(nombre);

            addMouseListener(new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {
                    encima = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    encima = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            Color color = fondo;

            if (encima) {
                color = fondo.brighter();
            }

            if (getModel().isPressed()) {
                color = fondo.darker();
            }

            g2.setColor(color);
            g2.fillRoundRect(0, 0, w - 1, h - 1, 26, 26);

            g2.setColor(new Color(
                    acento.getRed(),
                    acento.getGreen(),
                    acento.getBlue(), 60));

            g2.drawRoundRect(0, 0, w - 1, h - 1, 26, 26);

            // Numero.
            g2.setColor(new Color(255, 255, 255, 200));
            g2.fillOval(24, 20, 48, 48);

            g2.setColor(acento);
            g2.setFont(new Font(
                    "SansSerif", Font.BOLD, 16));

            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(numero,
                    48 - fm.stringWidth(numero) / 2,
                    51);

            // Textos: usar la altura disponible.
            int yTitulo = Math.max(98, h / 2 + 5);
            int yDetalle = yTitulo + 29;

            // Evitar que la descripcion quede cortada.
            if (yDetalle > h - 22) {
                yDetalle = h - 22;
                yTitulo = yDetalle - 29;
            }

            g2.setColor(TEXTO);
            g2.setFont(new Font(
                    "SansSerif", Font.BOLD, 21));

            g2.drawString(nombre, 25, yTitulo);

            g2.setColor(SECUNDARIO);
            g2.setFont(new Font(
                    "SansSerif", Font.PLAIN, 15));

            g2.drawString(detalle, 25, yDetalle);

            g2.setColor(acento);
            g2.setFont(new Font(
                    "SansSerif", Font.BOLD, 22));

            g2.drawString(">", w - 43, 51);

            g2.dispose();
        }
    }
}
