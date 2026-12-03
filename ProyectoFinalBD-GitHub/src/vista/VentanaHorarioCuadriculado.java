package vista;

import java.awt.BasicStroke;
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
import java.awt.event.MouseEvent;
import java.awt.geom.Line2D;
import java.util.ArrayList;
import java.util.Arrays;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

import dao.HorarioEstudianteDAO;
import dao.InscripcionDAO;

public class VentanaHorarioCuadriculado extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color FONDO = new Color(248, 249, 252);
    private static final Color TEXTO = new Color(49, 56, 70);
    private static final Color SECUNDARIO = new Color(114, 122, 138);
    private static final Color ROSA = new Color(250, 232, 241);
    private static final Color ROSA_TEXTO = new Color(139, 81, 112);
    private static final Color LINEA = new Color(49, 49, 49);

    private JComboBox<String> cmbEstudiante;
    private JComboBox<String> cmbPeriodo;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private ArrayList<String[]> estudiantes = new ArrayList<>();

    private final InscripcionDAO inscripcionDAO = new InscripcionDAO();
    private final HorarioEstudianteDAO horarioDAO = new HorarioEstudianteDAO();

    private boolean cargando = false;

    public VentanaHorarioCuadriculado() {
        setTitle("Horario Cuadriculado");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(1180, 820);
        setLocationRelativeTo(null);

        JPanel principal = new JPanel(new BorderLayout(0, 16));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(18, 25, 18, 25));

        JPanel encabezado = new PanelRedondeado(ROSA);
        encabezado.setLayout(new BorderLayout());
        encabezado.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel titulo = new JLabel("Horario cuadriculado");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 27));
        titulo.setForeground(TEXTO);

        JLabel subtitulo = new JLabel("Consulta del horario semanal por estudiante y per\u00edodo acad\u00e9mico");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 5));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(subtitulo);

        JLabel numeroModulo = new JLabel("M\u00d3DULO 05");
        numeroModulo.setFont(new Font("SansSerif", Font.BOLD, 13));
        numeroModulo.setForeground(ROSA_TEXTO);

        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(numeroModulo, BorderLayout.EAST);

        JPanel filtros = new PanelRedondeado(Color.WHITE);
        filtros.setLayout(new BorderLayout(18, 0));
        filtros.setBorder(new EmptyBorder(16, 22, 16, 22));

        cmbEstudiante = crearCombo();
        cmbPeriodo = crearCombo();
        cmbEstudiante.setMaximumRowCount(12);
        cmbPeriodo.setMaximumRowCount(12);

        JPanel campos = new JPanel(new GridLayout(1, 2, 18, 0));
        campos.setOpaque(false);
        campos.add(campoCombo("Estudiante", cmbEstudiante));
        campos.add(campoCombo("Per\u00edodo acad\u00e9mico", cmbPeriodo));

        JButton btnConsultar = new JButton("Consultar horario") {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed()
                        ? new Color(225, 203, 216)
                        : ROSA);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnConsultar.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnConsultar.setForeground(ROSA_TEXTO);
        btnConsultar.setFocusPainted(false);
        btnConsultar.setContentAreaFilled(false);
        btnConsultar.setBorderPainted(false);
        btnConsultar.setOpaque(false);
        btnConsultar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnConsultar.setPreferredSize(new Dimension(180, 43));

        JPanel espacioBoton = new JPanel(new BorderLayout());
        espacioBoton.setOpaque(false);
        espacioBoton.setBorder(new EmptyBorder(20, 0, 0, 0));
        espacioBoton.add(btnConsultar, BorderLayout.CENTER);

        filtros.add(campos, BorderLayout.CENTER);
        filtros.add(espacioBoton, BorderLayout.EAST);

        JPanel superior = new JPanel(new BorderLayout(0, 14));
        superior.setOpaque(false);
        superior.add(encabezado, BorderLayout.NORTH);
        superior.add(filtros, BorderLayout.CENTER);

        modeloTabla = new DefaultTableModel(new Object[0][0],
                new Object[] {"", "", "", "", "", "", ""}) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla) {
            private static final long serialVersionUID = 1L;

            @Override
            public String getToolTipText(MouseEvent evento) {
                int fila = rowAtPoint(evento.getPoint());
                int columna = columnAtPoint(evento.getPoint());
                if (fila < 0 || columna < 0) {
                    return null;
                }
                Object valor = getValueAt(fila, columna);
                return valor == null ? null : valor.toString();
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getRowCount() == 0 || getColumnCount() == 0) {
                    return;
                }

                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(LINEA);
                g2.setStroke(new BasicStroke(1.4f));
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);

                int ancho = 0;
                for (int i = 0; i < getColumnCount(); i++) {
                    ancho += getColumnModel().getColumn(i).getWidth();
                }

                int alto = 0;
                for (int i = 0; i < getRowCount(); i++) {
                    alto += getRowHeight(i);
                }

                float x = 0.7f;
                g2.draw(new Line2D.Float(x, 0.7f, x, alto - 0.7f));

                int recorridoX = 0;
                for (int i = 0; i < getColumnCount(); i++) {
                    recorridoX += getColumnModel().getColumn(i).getWidth();
                    x = recorridoX == ancho ? recorridoX - 0.7f : recorridoX + 0.5f;
                    g2.draw(new Line2D.Float(x, 0.7f, x, alto - 0.7f));
                }

                float y = 0.7f;
                g2.draw(new Line2D.Float(0.7f, y, ancho - 0.7f, y));

                int recorridoY = 0;
                for (int i = 0; i < getRowCount(); i++) {
                    recorridoY += getRowHeight(i);
                    y = recorridoY == alto ? recorridoY - 0.7f : recorridoY + 0.5f;
                    g2.draw(new Line2D.Float(0.7f, y, ancho - 0.7f, y));
                }

                g2.dispose();
            }
        };

        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setBackground(Color.WHITE);
        tabla.setForeground(Color.BLACK);
        tabla.setShowGrid(false);
        tabla.setRowHeight(32);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setFillsViewportHeight(false);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.setRowSelectionAllowed(false);
        tabla.setColumnSelectionAllowed(false);
        tabla.setCellSelectionEnabled(false);
        tabla.setAutoCreateRowSorter(false);
        tabla.setTableHeader(null);
        tabla.setDefaultRenderer(Object.class, new CeldaHorario());

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(LINEA, 1));
        scroll.setBackground(Color.WHITE);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        JLabel tituloTabla = new JLabel("Horario semanal del estudiante");
        tituloTabla.setFont(new Font("SansSerif", Font.BOLD, 17));
        tituloTabla.setForeground(TEXTO);

        JLabel indicacion = new JLabel("Distribuci\u00f3n de clases por d\u00eda y hora");
        indicacion.setFont(new Font("SansSerif", Font.PLAIN, 12));
        indicacion.setForeground(SECUNDARIO);

        JPanel encabezadoTabla = new JPanel(new BorderLayout());
        encabezadoTabla.setOpaque(false);
        encabezadoTabla.add(tituloTabla, BorderLayout.WEST);
        encabezadoTabla.add(indicacion, BorderLayout.EAST);

        JPanel panelHorario = new PanelRedondeado(Color.WHITE);
        panelHorario.setLayout(new BorderLayout(0, 18));
        panelHorario.setBorder(new EmptyBorder(16, 20, 20, 20));
        panelHorario.add(encabezadoTabla, BorderLayout.NORTH);
        panelHorario.add(scroll, BorderLayout.CENTER);

        JPanel areaHorario = new JPanel(new BorderLayout());
        areaHorario.setOpaque(false);
        areaHorario.add(Box.createVerticalStrut(24), BorderLayout.NORTH);
        areaHorario.add(panelHorario, BorderLayout.CENTER);

        principal.add(superior, BorderLayout.NORTH);
        principal.add(areaHorario, BorderLayout.CENTER);
        setContentPane(principal);

        btnConsultar.addActionListener(e -> consultarHorario());
        cmbEstudiante.addActionListener(e -> {
            if (!cargando) {
                limpiarHorario();
            }
        });
        cmbPeriodo.addActionListener(e -> {
            if (!cargando) {
                limpiarHorario();
            }
        });

        cargarDatos();
        limpiarHorario();
    }

    private JComboBox<String> crearCombo() {
        JComboBox<String> combo = new JComboBox<>();
        combo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        combo.setForeground(TEXTO);
        combo.setBackground(new Color(250, 251, 253));
        combo.setPreferredSize(new Dimension(200, 39));
        return combo;
    }

    private JPanel campoCombo(String etiqueta, JComboBox<String> combo) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setOpaque(false);
        JLabel titulo = new JLabel(etiqueta);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 12));
        titulo.setForeground(SECUNDARIO);
        panel.add(titulo, BorderLayout.NORTH);
        panel.add(combo, BorderLayout.CENTER);
        return panel;
    }

    private void cargarDatos() {
        cargando = true;
        try {
            estudiantes = inscripcionDAO.listarEstudiantes();
            cmbEstudiante.removeAllItems();
            cmbPeriodo.removeAllItems();

            for (String[] estudiante : estudiantes) {
                cmbEstudiante.addItem(estudiante[0] + " - " + estudiante[1]);
            }

            for (String periodo : inscripcionDAO.listarPeriodos()) {
                cmbPeriodo.addItem(periodo);
            }
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudieron cargar estudiantes y per\u00edodos.\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            cargando = false;
        }
    }

    private void consultarHorario() {
        int indice = cmbEstudiante.getSelectedIndex();
        String codigoPeriodo = (String) cmbPeriodo.getSelectedItem();

        if (indice < 0 || indice >= estudiantes.size() || codigoPeriodo == null) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un estudiante y un per\u00edodo.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String idEstudiante = estudiantes.get(indice)[0].trim();
        HorarioEstudianteDAO.ResultadoHorario resultado =
                horarioDAO.consultar(idEstudiante, codigoPeriodo);

        if (resultado.estudiante == null || resultado.estudiante.trim().isEmpty()) {
            limpiarHorario();
            JOptionPane.showMessageDialog(this,
                    "No se encontraron datos para la selecci\u00f3n o fall\u00f3 la consulta.",
                    "Sin resultados", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String[] encabezados = resultado.columnas;
        int cantidadColumnas = encabezados.length;
        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(new String[cantidadColumnas]);

        String[] datosEstudiante = filaVacia(cantidadColumnas);
        poner(datosEstudiante, 0, "Estudiante:");
        poner(datosEstudiante, 1, idEstudiante);
        String nombreFormateado = formatearNombre(resultado.nombres, resultado.apellidos);
        poner(datosEstudiante, 2, nombreFormateado.isEmpty()
                ? resultado.estudiante : nombreFormateado);
        poner(datosEstudiante, 3, resultado.carrera);
        modeloTabla.addRow(datosEstudiante);

        String[] datosPeriodo = filaVacia(cantidadColumnas);
        poner(datosPeriodo, 0, "Per\u00edodo:");
        poner(datosPeriodo, 1, codigoPeriodo);
        modeloTabla.addRow(datosPeriodo);

        modeloTabla.addRow(filaVacia(cantidadColumnas));
        modeloTabla.addRow(encabezados.clone());

        for (String[] fila : resultado.filas) {
            modeloTabla.addRow(fila);
        }

        configurarFilas();
        ajustarColumnas();
    }

    private void limpiarHorario() {
        String[] encabezados = {
                "Hora/D\u00eda", "Lunes", "Martes", "Mi\u00e9rcoles",
                "Jueves", "Viernes", "S\u00e1bado"
        };

        modeloTabla.setRowCount(0);
        modeloTabla.setColumnIdentifiers(new String[encabezados.length]);
        modeloTabla.addRow(filaVacia(encabezados.length));
        modeloTabla.addRow(filaVacia(encabezados.length));
        modeloTabla.addRow(filaVacia(encabezados.length));
        modeloTabla.addRow(encabezados);

        for (int hora = 7; hora <= 22; hora++) {
            String[] fila = filaVacia(encabezados.length);
            fila[0] = String.format("%02d:00", hora);
            modeloTabla.addRow(fila);
        }

        configurarFilas();
        ajustarColumnas();
    }

    private void configurarFilas() {
        tabla.setRowHeight(36);
        if (tabla.getRowCount() >= 4) {
            tabla.setRowHeight(0, 72);
            tabla.setRowHeight(1, 40);
            tabla.setRowHeight(2, 23);
            tabla.setRowHeight(3, 46);
        }
    }

    private String formatearNombre(String nombres, String apellidos) {
        if (nombres == null || nombres.trim().isEmpty()
                || apellidos == null || apellidos.trim().isEmpty()) {
            return "";
        }

        String[] nombresSeparados = nombres.trim().split("\\s+");
        String[] apellidosSeparados = apellidos.trim().split("\\s+");
        StringBuilder nombre = new StringBuilder(nombresSeparados[0]);

        for (int i = 1; i < nombresSeparados.length; i++) {
            nombre.append(" ")
                    .append(nombresSeparados[i].substring(0, 1).toUpperCase())
                    .append(".");
        }

        nombre.append("\n").append(apellidosSeparados[0]);

        for (int i = 1; i < apellidosSeparados.length; i++) {
            nombre.append(" ")
                    .append(apellidosSeparados[i].substring(0, 1).toUpperCase())
                    .append(".");
        }

        return nombre.toString();
    }

    private String[] filaVacia(int cantidad) {
        String[] fila = new String[cantidad];
        Arrays.fill(fila, "");
        return fila;
    }

    private void poner(String[] fila, int columna, String valor) {
        if (columna >= 0 && columna < fila.length) {
            fila[columna] = valor == null ? "" : valor.trim();
        }
    }

    private void ajustarColumnas() {
        int[] proporciones = {12, 14, 15, 15, 15, 15, 14};
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            TableColumn columna = tabla.getColumnModel().getColumn(i);
            columna.setMinWidth(i == 0 ? 95 : 105);
            columna.setPreferredWidth(proporciones[Math.min(i, proporciones.length - 1)] * 12);
        }
    }

    private static class CeldaHorario extends JTextArea implements TableCellRenderer {
        private static final long serialVersionUID = 1L;

        CeldaHorario() {
            setEditable(false);
            setLineWrap(true);
            setWrapStyleWord(true);
            setOpaque(true);
            setBackground(Color.WHITE);
            setForeground(Color.BLACK);
            setBorder(new EmptyBorder(3, 8, 3, 8));
        }

        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor,
                boolean seleccionado, boolean foco, int fila, int columna) {
            setText(valor == null ? "" : valor.toString());
            if (fila == 3) {
                setFont(new Font("SansSerif", Font.BOLD, 16));
            } else if (fila == 2) {
                setFont(new Font("SansSerif", Font.PLAIN, 13));
            } else if (fila >= 4) {
                setFont(new Font("SansSerif", Font.BOLD, 14));
            } else {
                setFont(new Font("SansSerif", Font.BOLD, 14));
            }
            setBackground(Color.WHITE);
            setForeground(Color.BLACK);
            return this;
        }
    }

    private static class PanelRedondeado extends JPanel {
        private static final long serialVersionUID = 1L;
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
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            g2.dispose();
        }
    }
}
