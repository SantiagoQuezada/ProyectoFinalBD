package vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;

import dao.EstudianteDAO;
import dao.InformeInscripcionDAO;
import dao.InscripcionDAO;
import modelo.Estudiante;

public class VentanaInformeInscripcion extends JFrame {

    private static final Color FONDO = new Color(248, 250, 253);
    private static final Color TEXTO = new Color(48, 57, 73);
    private static final Color SECUNDARIO = new Color(112, 122, 140);
    private static final Color AMARILLO = new Color(255, 242, 213);
    private static final Color AMARILLO_OSCURO = new Color(160, 122, 57);

    private JComboBox<String> cmbEstudiante;
    private JComboBox<String> cmbPeriodo;

    private JLabel lblPeriodo;
    private JLabel lblEstudiante;
    private JLabel lblCarrera;
    private JLabel lblTotalGrupos;
    private JLabel lblTotalCreditos;
    private JLabel lblEstado;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private ArrayList<String[]> estudiantes = new ArrayList<>();

    private final InscripcionDAO inscripcionDAO = new InscripcionDAO();
    private final InformeInscripcionDAO informeDAO = new InformeInscripcionDAO();
    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    public VentanaInformeInscripcion() {
        setTitle("Informe de Inscripcion");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel principal = new JPanel(new BorderLayout(0, 16));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(18, 25, 18, 25));

        // Encabezado.
        JLabel titulo = new JLabel("Informe de inscripcion");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Consulta del resumen academico de cada estudiante");
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descripcion.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(descripcion);

        JLabel modulo = new JLabel("MODULO 06");
        modulo.setFont(new Font("SansSerif", Font.BOLD, 13));
        modulo.setForeground(AMARILLO_OSCURO);

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);
        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(modulo, BorderLayout.EAST);

        // Seleccion del estudiante y periodo.
        PanelRedondeado panelSeleccion = new PanelRedondeado(Color.WHITE);
        panelSeleccion.setLayout(new BorderLayout(0, 12));
        panelSeleccion.setBorder(new EmptyBorder(18, 22, 18, 22));

        JLabel tituloSeleccion = new JLabel("Consultar inscripcion");
        tituloSeleccion.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloSeleccion.setForeground(TEXTO);

        cmbEstudiante = crearCombo();
        cmbPeriodo = crearCombo();

        JPanel campos = new JPanel(new GridLayout(1, 2, 18, 0));
        campos.setOpaque(false);
        campos.add(grupoCampo("Estudiante", cmbEstudiante));
        campos.add(grupoCampo("Periodo academico", cmbPeriodo));

        JButton btnConsultar = crearBoton(
                "Generar informe", AMARILLO, AMARILLO_OSCURO);
        JButton btnLimpiar = crearBoton(
                "Limpiar informe", new Color(239, 233, 250),
                new Color(112, 89, 151));

        JPanel botones = new JPanel(new GridLayout(1, 2, 14, 0));
        botones.setOpaque(false);
        botones.add(btnConsultar);
        botones.add(btnLimpiar);

        JPanel zonaSeleccion = new JPanel(new BorderLayout(0, 12));
        zonaSeleccion.setOpaque(false);
        zonaSeleccion.add(campos, BorderLayout.CENTER);
        zonaSeleccion.add(botones, BorderLayout.SOUTH);

        panelSeleccion.add(tituloSeleccion, BorderLayout.NORTH);
        panelSeleccion.add(zonaSeleccion, BorderLayout.CENTER);

        // Datos academicos.
        PanelRedondeado panelDatos = new PanelRedondeado(
                new Color(255, 249, 235));
        panelDatos.setLayout(new BorderLayout(0, 12));
        panelDatos.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel tituloDatos = new JLabel("Informacion academica");
        tituloDatos.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloDatos.setForeground(AMARILLO_OSCURO);

        lblPeriodo = crearEtiquetaDato("Periodo academico: -");
        lblEstudiante = crearEtiquetaDato("Estudiante: -");
        lblCarrera = crearEtiquetaDato("Carrera: -");

        JPanel datos = new JPanel(new GridLayout(3, 1, 0, 8));
        datos.setOpaque(false);
        datos.add(lblPeriodo);
        datos.add(lblEstudiante);
        datos.add(lblCarrera);

        panelDatos.add(tituloDatos, BorderLayout.NORTH);
        panelDatos.add(datos, BorderLayout.CENTER);

        JPanel parteSuperior = new JPanel(new BorderLayout(0, 13));
        parteSuperior.setOpaque(false);
        parteSuperior.add(encabezado, BorderLayout.NORTH);
        parteSuperior.add(panelSeleccion, BorderLayout.CENTER);
        parteSuperior.add(panelDatos, BorderLayout.SOUTH);

        // Tabla de grupos inscritos.
        PanelRedondeado panelTabla = new PanelRedondeado(Color.WHITE);
        panelTabla.setLayout(new BorderLayout(0, 12));
        panelTabla.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel tituloTabla = new JLabel("Grupos inscritos");
        tituloTabla.setFont(new Font("SansSerif", Font.BOLD, 19));
        tituloTabla.setForeground(TEXTO);

        lblEstado = new JLabel("Selecciona un estudiante y genera el informe");
        lblEstado.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblEstado.setForeground(SECUNDARIO);

        JPanel encabezadoTabla = new JPanel(new BorderLayout());
        encabezadoTabla.setOpaque(false);
        encabezadoTabla.add(tituloTabla, BorderLayout.WEST);
        encabezadoTabla.add(lblEstado, BorderLayout.EAST);

        modeloTabla = new DefaultTableModel(new String[] {
                "Id asignatura", "Numero grupo", "Nombre de la asignatura",
                "Creditos", "Horario condensado"
        }, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabla.setForeground(TEXTO);
        tabla.setRowHeight(42);
        tabla.setFillsViewportHeight(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setShowVerticalLines(false);
        tabla.setShowHorizontalLines(true);
        tabla.setGridColor(new Color(237, 240, 244));
        tabla.setSelectionBackground(AMARILLO);
        tabla.setSelectionForeground(TEXTO);
        tabla.setAutoCreateRowSorter(true);

        int[] proporciones = {13, 12, 35, 10, 30};
        for (int i = 0; i < proporciones.length; i++) {
            TableColumn columna = tabla.getColumnModel().getColumn(i);
            columna.setMinWidth(65);
            columna.setPreferredWidth(proporciones[i] * 12);
        }

        DefaultTableCellRenderer renderizador = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object valor, boolean seleccionado,
                    boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(
                        t, valor, seleccionado, foco, fila, columna);
                setBorder(new EmptyBorder(0, 12, 0, 12));
                setBackground(seleccionado ? AMARILLO
                        : (fila % 2 == 0 ? Color.WHITE
                                : new Color(247, 249, 252)));
                setForeground(TEXTO);
                setToolTipText(valor == null ? null : valor.toString());
                return this;
            }
        };
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i)
                    .setCellRenderer(renderizador);
        }

        JTableHeader cabecera = tabla.getTableHeader();
        cabecera.setFont(new Font("SansSerif", Font.BOLD, 13));
        cabecera.setBackground(new Color(255, 245, 225));
        cabecera.setForeground(TEXTO);
        cabecera.setPreferredSize(new Dimension(0, 46));
        cabecera.setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(
                new Color(233, 238, 243)));
        scroll.getViewport().setBackground(Color.WHITE);

        panelTabla.add(encabezadoTabla, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);

        // Tarjetas con totales.
        PanelRedondeado panelGrupos = new PanelRedondeado(
                new Color(220, 240, 232));
        panelGrupos.setLayout(new BorderLayout(0, 8));
        panelGrupos.setBorder(new EmptyBorder(17, 22, 17, 22));
        JLabel textoGrupos = new JLabel("TOTAL DE GRUPOS");
        textoGrupos.setFont(new Font("SansSerif", Font.BOLD, 13));
        textoGrupos.setForeground(new Color(48, 111, 84));
        lblTotalGrupos = new JLabel("0");
        lblTotalGrupos.setFont(new Font("SansSerif", Font.BOLD, 27));
        lblTotalGrupos.setForeground(new Color(48, 111, 84));
        panelGrupos.add(textoGrupos, BorderLayout.NORTH);
        panelGrupos.add(lblTotalGrupos, BorderLayout.CENTER);

        PanelRedondeado panelCreditos = new PanelRedondeado(
                new Color(222, 237, 252));
        panelCreditos.setLayout(new BorderLayout(0, 8));
        panelCreditos.setBorder(new EmptyBorder(17, 22, 17, 22));
        JLabel textoCreditos = new JLabel("TOTAL DE CREDITOS");
        textoCreditos.setFont(new Font("SansSerif", Font.BOLD, 13));
        textoCreditos.setForeground(new Color(55, 103, 160));
        lblTotalCreditos = new JLabel("0");
        lblTotalCreditos.setFont(new Font("SansSerif", Font.BOLD, 27));
        lblTotalCreditos.setForeground(new Color(55, 103, 160));
        panelCreditos.add(textoCreditos, BorderLayout.NORTH);
        panelCreditos.add(lblTotalCreditos, BorderLayout.CENTER);

        JPanel resumen = new JPanel(new GridLayout(1, 2, 16, 0));
        resumen.setOpaque(false);
        resumen.add(panelGrupos);
        resumen.add(panelCreditos);

        principal.add(parteSuperior, BorderLayout.NORTH);
        principal.add(panelTabla, BorderLayout.CENTER);
        principal.add(resumen, BorderLayout.SOUTH);
        setContentPane(principal);

        btnConsultar.addActionListener(e -> generarInforme());
        btnLimpiar.addActionListener(e -> limpiarInforme());

        cargarDatos();
    }

    private JComboBox<String> crearCombo() {
        JComboBox<String> combo = new JComboBox<>();
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        combo.setBackground(new Color(249, 250, 252));
        combo.setForeground(TEXTO);
        combo.setPreferredSize(new Dimension(250, 38));
        return combo;
    }

    private JPanel grupoCampo(String nombre, JComponent campo) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        JLabel etiqueta = new JLabel(nombre);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiqueta.setForeground(SECUNDARIO);
        panel.add(etiqueta, BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }

    private JLabel crearEtiquetaDato(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.PLAIN, 15));
        etiqueta.setForeground(TEXTO);
        return etiqueta;
    }

    private JButton crearBoton(String texto, Color fondo, Color colorTexto) {
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? fondo.darker() : fondo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setOpaque(false);
        boton.setForeground(colorTexto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 14));
        boton.setPreferredSize(new Dimension(190, 44));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
    }

    private static class PanelRedondeado extends JPanel {
        private final Color color;

        PanelRedondeado(Color color) {
            this.color = color;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
            g2.dispose();
        }
    }

    private void cargarDatos() {
        estudiantes = inscripcionDAO.listarEstudiantes();
        cmbEstudiante.removeAllItems();
        cmbPeriodo.removeAllItems();

        for (String[] estudiante : estudiantes) {
            cmbEstudiante.addItem(estudiante[0] + " - " + estudiante[1]);
        }
        for (String periodo : inscripcionDAO.listarPeriodos()) {
            cmbPeriodo.addItem(periodo);
        }
        limpiarInforme();
    }

    private void limpiarInforme() {
        modeloTabla.setRowCount(0);
        lblPeriodo.setText("Periodo academico: -");
        lblEstudiante.setText("Estudiante: -");
        lblCarrera.setText("Carrera: -");
        lblTotalGrupos.setText("0");
        lblTotalCreditos.setText("0");
        lblEstado.setText("Selecciona un estudiante y genera el informe");
    }

    // Convierte "Juan Alberto" + "Luna Perez" en "Juan A. Luna P.".
    // Si la base solo contiene "Juan" + "Luna", muestra "Juan Luna".
    private String formatearNombre(String nombres, String apellidos) {
        String n = nombres == null ? "" : nombres.trim();
        String a = apellidos == null ? "" : apellidos.trim();
        if (n.isEmpty() || a.isEmpty()) {
            return (n + " " + a).trim();
        }

        String[] partesNombre = n.split("\\s+");
        String[] partesApellido = a.split("\\s+");
        StringBuilder resultado = new StringBuilder(partesNombre[0]);

        for (int i = 1; i < partesNombre.length; i++) {
            resultado.append(" ")
                    .append(inicial(partesNombre[i])).append(".");
        }

        resultado.append(" ").append(partesApellido[0]);

        for (int i = 1; i < partesApellido.length; i++) {
            resultado.append(" ")
                    .append(inicial(partesApellido[i])).append(".");
        }

        return resultado.toString();
    }

    private String inicial(String palabra) {
        String limpio = palabra.replace(".", "").trim();
        return limpio.isEmpty() ? "" : limpio.substring(0, 1).toUpperCase(Locale.ROOT);
    }

    private String nombreParaInforme(String idEstudiante, String nombreRespaldo) {
        // Se usan Nombre y Apellido por separado para no adivinar
        // donde termina el nombre y comienza el apellido.
        for (Estudiante e : estudianteDAO.listar()) {
            if (e.getIdEstudiante() != null
                    && e.getIdEstudiante().trim().equals(idEstudiante.trim())) {
                String formateado = formatearNombre(
                        e.getNombre(), e.getApellido());
                if (!formateado.isEmpty()) {
                    return formateado;
                }
            }
        }
        return nombreRespaldo == null ? "" : nombreRespaldo.trim();
    }

    private void generarInforme() {
        int indice = cmbEstudiante.getSelectedIndex();
        String periodo = (String) cmbPeriodo.getSelectedItem();

        if (indice < 0 || periodo == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un estudiante y un periodo.");
            return;
        }

        limpiarInforme();
        String idEstudiante = estudiantes.get(indice)[0].trim();
        String[] datos = informeDAO.obtenerDatos(idEstudiante, periodo);

        if (datos == null) {
            lblEstado.setText("Sin inscripcion registrada");
            JOptionPane.showMessageDialog(this,
                    "El estudiante no tiene una inscripcion registrada en este periodo.");
            return;
        }

        if (datos.length < 5) {
            lblEstado.setText("Error al cargar el informe");
            JOptionPane.showMessageDialog(this,
                    "La consulta del informe devolvio datos incompletos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nombre = nombreParaInforme(idEstudiante, datos[3]);
        lblPeriodo.setText("Periodo academico: " + datos[0] + " - " + datos[1]);
        lblEstudiante.setText("Estudiante: " + idEstudiante + " - " + nombre);
        lblCarrera.setText("Carrera: " + datos[4]);

        ArrayList<String[]> grupos = informeDAO.obtenerGrupos(idEstudiante, periodo);
        int totalCreditos = 0;

        for (String[] grupo : grupos) {
            if (grupo.length < 5) {
                JOptionPane.showMessageDialog(this,
                        "Un registro del informe no contiene los cinco datos requeridos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                limpiarInforme();
                return;
            }

            modeloTabla.addRow(new Object[] {
                    grupo[0], grupo[1], grupo[2], grupo[3], grupo[4]
            });

            try {
                totalCreditos += Integer.parseInt(grupo[3].trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Los creditos de una asignatura no son numericos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                limpiarInforme();
                return;
            }
        }

        lblTotalGrupos.setText(String.valueOf(grupos.size()));
        lblTotalCreditos.setText(String.valueOf(totalCreditos));
        lblEstado.setText(grupos.size() + " grupos encontrados");
    }
}
