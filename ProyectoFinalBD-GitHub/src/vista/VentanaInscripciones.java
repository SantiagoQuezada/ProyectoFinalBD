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

import dao.GruposDisponiblesDAO;
import dao.InscripcionDAO;

public class VentanaInscripciones extends JFrame {

    private static final Color FONDO = new Color(248, 250, 253);
    private static final Color TEXTO = new Color(48, 57, 73);
    private static final Color SECUNDARIO = new Color(112, 122, 140);
    private static final Color AZUL = new Color(222, 237, 252);
    private static final Color AZUL_OSCURO = new Color(71, 118, 174);
    private static final Color VERDE = new Color(220, 240, 232);
    private static final Color ROJO = new Color(251, 226, 229);

    private JComboBox<String> cmbEstudiante;
    private JComboBox<String> cmbPeriodo;

    private JTable tablaDisponibles;
    private JTable tablaInscritos;
    private JTable tablaHorario;

    private DefaultTableModel modeloDisponibles;
    private DefaultTableModel modeloInscritos;
    private DefaultTableModel modeloHorario;

    private JLabel lblTotalDisponibles;
    private JLabel lblTotalInscritos;
    private JLabel lblCreditos;
    private JLabel lblGrupoSeleccionado;

    private ArrayList<String[]> estudiantes = new ArrayList<>();

    private final InscripcionDAO dao = new InscripcionDAO();
    private final GruposDisponiblesDAO disponiblesDAO =
            new GruposDisponiblesDAO();

    private boolean cargando = false;
    private boolean cambiandoSeleccion = false;

    public VentanaInscripciones() {
        setTitle("Inscripcion de Grupos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel principal = new JPanel(new BorderLayout(0, 14));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(16, 24, 16, 24));

        // ENCABEZADO
        JLabel titulo = new JLabel("Inscripcion de grupos");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Administracion de inscripciones por estudiante y periodo academico");
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descripcion.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(descripcion);

        JLabel modulo = new JLabel("MODULO 04");
        modulo.setFont(new Font("SansSerif", Font.BOLD, 13));
        modulo.setForeground(AZUL_OSCURO);

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);
        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(modulo, BorderLayout.EAST);

        // ESTUDIANTE Y PERIODO
        PanelRedondeado panelSeleccion = new PanelRedondeado(Color.WHITE);
        panelSeleccion.setLayout(new BorderLayout(0, 10));
        panelSeleccion.setBorder(new EmptyBorder(14, 20, 14, 20));

        JLabel tituloSeleccion = new JLabel("Datos de la inscripcion");
        tituloSeleccion.setFont(new Font("SansSerif", Font.BOLD, 17));
        tituloSeleccion.setForeground(TEXTO);

        cmbEstudiante = crearCombo();
        cmbPeriodo = crearCombo();

        JPanel camposSeleccion = new JPanel(new GridLayout(1, 2, 20, 0));
        camposSeleccion.setOpaque(false);
        camposSeleccion.add(grupoCampo("Estudiante", cmbEstudiante));
        camposSeleccion.add(grupoCampo("Periodo academico", cmbPeriodo));

        panelSeleccion.add(tituloSeleccion, BorderLayout.NORTH);
        panelSeleccion.add(camposSeleccion, BorderLayout.CENTER);

        // TABLAS
        modeloDisponibles = new DefaultTableModel(new String[] {
                "Codigo", "Grupo", "Asignatura", "Creditos",
                "Horario", "Cupo", "Inscritos", "Disponibles"
        }, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        modeloInscritos = new DefaultTableModel(new String[] {
                "Codigo", "Grupo", "Asignatura", "Creditos", "Horario"
        }, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaDisponibles = crearTabla(modeloDisponibles, AZUL);
        tablaInscritos = crearTabla(modeloInscritos, VERDE);
        ajustarColumnas(tablaDisponibles,
                new int[] {11, 8, 26, 9, 24, 7, 7, 8});
        ajustarColumnas(tablaInscritos,
                new int[] {13, 10, 35, 12, 30});

        // GRUPOS DISPONIBLES
        PanelRedondeado panelDisponibles = new PanelRedondeado(Color.WHITE);
        panelDisponibles.setLayout(new BorderLayout(0, 9));
        panelDisponibles.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel tituloDisponibles = new JLabel("Grupos disponibles");
        tituloDisponibles.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloDisponibles.setForeground(TEXTO);

        lblTotalDisponibles = new JLabel("0 grupos disponibles");
        lblTotalDisponibles.setForeground(SECUNDARIO);
        lblTotalDisponibles.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JButton btnInscribir = crearBoton(
                "Inscribir grupo seleccionado", AZUL, AZUL_OSCURO);

        JPanel superiorDisponibles = new JPanel(new BorderLayout());
        superiorDisponibles.setOpaque(false);
        superiorDisponibles.add(tituloDisponibles, BorderLayout.WEST);
        superiorDisponibles.add(lblTotalDisponibles, BorderLayout.EAST);

        panelDisponibles.add(superiorDisponibles, BorderLayout.NORTH);
        panelDisponibles.add(crearScroll(tablaDisponibles), BorderLayout.CENTER);
        panelDisponibles.add(btnInscribir, BorderLayout.SOUTH);

        // GRUPOS INSCRITOS
        PanelRedondeado panelInscritos = new PanelRedondeado(Color.WHITE);
        panelInscritos.setLayout(new BorderLayout(0, 9));
        panelInscritos.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel tituloInscritos = new JLabel("Grupos inscritos");
        tituloInscritos.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloInscritos.setForeground(TEXTO);

        lblTotalInscritos = new JLabel("Total de grupos: 0");
        lblTotalInscritos.setForeground(new Color(48, 111, 84));
        lblTotalInscritos.setFont(new Font("SansSerif", Font.BOLD, 13));

        lblCreditos = new JLabel("Total de creditos: 0");
        lblCreditos.setForeground(new Color(48, 111, 84));
        lblCreditos.setFont(new Font("SansSerif", Font.BOLD, 13));

        JPanel totales = new JPanel(new java.awt.FlowLayout(
                java.awt.FlowLayout.LEFT, 25, 0));
        totales.setOpaque(false);
        totales.add(lblTotalInscritos);
        totales.add(lblCreditos);

        JButton btnRetirar = crearBoton(
                "Retirar grupo seleccionado", ROJO, new Color(165, 75, 88));

        JPanel superiorInscritos = new JPanel(new BorderLayout());
        superiorInscritos.setOpaque(false);
        superiorInscritos.add(tituloInscritos, BorderLayout.WEST);
        superiorInscritos.add(totales, BorderLayout.EAST);

        panelInscritos.add(superiorInscritos, BorderLayout.NORTH);
        panelInscritos.add(crearScroll(tablaInscritos), BorderLayout.CENTER);
        panelInscritos.add(btnRetirar, BorderLayout.SOUTH);

        JPanel panelTablas = new JPanel(new GridLayout(2, 1, 0, 14));
        panelTablas.setOpaque(false);
        panelTablas.add(panelDisponibles);
        panelTablas.add(panelInscritos);

        // HORARIO DETALLADO
        modeloHorario = new DefaultTableModel(new String[] {
                "Dia de la semana", "Hora de inicio", "Hora de finalizacion"
        }, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaHorario = crearTabla(modeloHorario, new Color(235, 228, 250));
        ajustarColumnas(tablaHorario, new int[] {40, 30, 30});

        PanelRedondeado panelHorario = new PanelRedondeado(Color.WHITE);
        panelHorario.setLayout(new BorderLayout(0, 9));
        panelHorario.setBorder(new EmptyBorder(12, 18, 12, 18));

        JLabel tituloHorario = new JLabel("Horario detallado");
        tituloHorario.setFont(new Font("SansSerif", Font.BOLD, 17));
        tituloHorario.setForeground(TEXTO);

        lblGrupoSeleccionado = new JLabel(
                "Selecciona un grupo disponible o inscrito");
        lblGrupoSeleccionado.setForeground(SECUNDARIO);
        lblGrupoSeleccionado.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JPanel cabeceraHorario = new JPanel(new BorderLayout());
        cabeceraHorario.setOpaque(false);
        cabeceraHorario.add(tituloHorario, BorderLayout.WEST);
        cabeceraHorario.add(lblGrupoSeleccionado, BorderLayout.EAST);

        panelHorario.add(cabeceraHorario, BorderLayout.NORTH);
        panelHorario.add(crearScroll(tablaHorario), BorderLayout.CENTER);
        panelHorario.setPreferredSize(new Dimension(950, 170));

        // PANTALLA COMPLETA, SIN JSplitPane
        JPanel superior = new JPanel(new BorderLayout(0, 12));
        superior.setOpaque(false);
        superior.add(encabezado, BorderLayout.NORTH);
        superior.add(panelSeleccion, BorderLayout.CENTER);

        principal.add(superior, BorderLayout.NORTH);
        principal.add(panelTablas, BorderLayout.CENTER);
        principal.add(panelHorario, BorderLayout.SOUTH);
        setContentPane(principal);

        // EVENTOS
        cmbEstudiante.addActionListener(e -> {
            if (!cargando) {
                cargarTablas();
            }
        });
        cmbPeriodo.addActionListener(e -> {
            if (!cargando) {
                cargarTablas();
            }
        });

        btnInscribir.addActionListener(e -> inscribirGrupo());
        btnRetirar.addActionListener(e -> retirarGrupo());

        tablaDisponibles.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarGrupo(tablaDisponibles, tablaInscritos);
            }
        });
        tablaInscritos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarGrupo(tablaInscritos, tablaDisponibles);
            }
        });

        cargarDatosIniciales();
    }

    private JComboBox<String> crearCombo() {
        JComboBox<String> combo = new JComboBox<>();
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        combo.setBackground(new Color(249, 250, 252));
        combo.setForeground(TEXTO);
        return combo;
    }

    private JPanel grupoCampo(String titulo, JComponent campo) {
        JPanel panel = new JPanel(new BorderLayout(0, 5));
        panel.setOpaque(false);
        JLabel etiqueta = new JLabel(titulo);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 12));
        etiqueta.setForeground(SECUNDARIO);
        panel.add(etiqueta, BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }

    private JButton crearBoton(String texto, Color fondo, Color colorTexto) {
        JButton boton = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? fondo.darker() : fondo);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 17, 17);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setOpaque(false);
        boton.setForeground(colorTexto);
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setPreferredSize(new Dimension(250, 39));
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

    private JTable crearTabla(DefaultTableModel modelo, Color seleccion) {
        JTable nueva = new JTable(modelo);
        nueva.setFont(new Font("SansSerif", Font.PLAIN, 13));
        nueva.setForeground(TEXTO);
        nueva.setRowHeight(32);
        nueva.setFillsViewportHeight(true);
        nueva.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        nueva.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        nueva.setShowVerticalLines(false);
        nueva.setShowHorizontalLines(true);
        nueva.setGridColor(new Color(236, 240, 244));
        nueva.setSelectionBackground(seleccion);
        nueva.setSelectionForeground(TEXTO);
        nueva.setAutoCreateRowSorter(true);

        DefaultTableCellRenderer render = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tabla, Object valor, boolean seleccionado,
                    boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(
                        tabla, valor, seleccionado, foco, fila, columna);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                if (seleccionado) {
                    setBackground(seleccion);
                } else if (fila % 2 == 0) {
                    setBackground(Color.WHITE);
                } else {
                    setBackground(new Color(247, 249, 252));
                }
                setForeground(TEXTO);
                return this;
            }
        };

        for (int i = 0; i < nueva.getColumnCount(); i++) {
            nueva.getColumnModel().getColumn(i).setCellRenderer(render);
        }
        JTableHeader cabecera = nueva.getTableHeader();
        cabecera.setFont(new Font("SansSerif", Font.BOLD, 12));
        cabecera.setBackground(new Color(231, 239, 247));
        cabecera.setForeground(TEXTO);
        cabecera.setPreferredSize(new Dimension(0, 37));
        cabecera.setReorderingAllowed(false);
        return nueva;
    }

    private void ajustarColumnas(JTable tabla, int[] proporciones) {
        for (int i = 0; i < tabla.getColumnCount(); i++) {
            TableColumn columna = tabla.getColumnModel().getColumn(i);
            columna.setMinWidth(55);
            columna.setPreferredWidth(proporciones[i] * 12);
        }
    }

    private JScrollPane crearScroll(JTable tabla) {
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(
                new Color(233, 238, 243)));
        scroll.getViewport().setBackground(Color.WHITE);
        return scroll;
    }

    private void cargarDatosIniciales() {
        cargando = true;
        try {
            estudiantes = dao.listarEstudiantes();
            cmbEstudiante.removeAllItems();
            cmbPeriodo.removeAllItems();
            for (String[] estudiante : estudiantes) {
                cmbEstudiante.addItem(estudiante[0] + " - " + estudiante[1]);
            }
            for (String periodo : dao.listarPeriodos()) {
                cmbPeriodo.addItem(periodo);
            }
        } finally {
            cargando = false;
        }
        cargarTablas();
    }

    private String estudianteSeleccionado() {
        int indice = cmbEstudiante.getSelectedIndex();
        if (indice < 0 || indice >= estudiantes.size()) {
            return null;
        }
        return estudiantes.get(indice)[0];
    }

    private String periodoSeleccionado() {
        return (String) cmbPeriodo.getSelectedItem();
    }

    private void cargarTablas() {
        if (cargando) {
            return;
        }
        cargando = true;
        try {
            tablaDisponibles.clearSelection();
            tablaInscritos.clearSelection();
            modeloDisponibles.setRowCount(0);
            modeloInscritos.setRowCount(0);
            modeloHorario.setRowCount(0);

            lblGrupoSeleccionado.setText(
                    "Selecciona un grupo disponible o inscrito");
            lblTotalDisponibles.setText("0 grupos disponibles");
            lblTotalInscritos.setText("Total de grupos: 0");
            lblCreditos.setText("Total de creditos: 0");

            String idEstudiante = estudianteSeleccionado();
            String periodo = periodoSeleccionado();
            if (idEstudiante == null || periodo == null) {
                return;
            }

            // Filtrado directamente desde SQL Server.
            // Excluye: periodos distintos, grupos llenos y asignaturas
            // que el estudiante ya inscribio en otro grupo.
            ArrayList<String[]> disponibles =
                    disponiblesDAO.listarDisponibles(idEstudiante, periodo);
            for (String[] grupo : disponibles) {
                modeloDisponibles.addRow(grupo);
            }
            lblTotalDisponibles.setText(
                    disponibles.size() + " grupos disponibles");

            ArrayList<String[]> inscritos =
                    dao.listarInscritos(idEstudiante, periodo);
            int totalCreditos = 0;
            for (String[] grupo : inscritos) {
                modeloInscritos.addRow(grupo);
                if (grupo.length > 3 && grupo[3] != null) {
                    try {
                        totalCreditos += Integer.parseInt(grupo[3].trim());
                    } catch (NumberFormatException ex) {
                        System.out.println("Credito no numerico: " + grupo[3]);
                    }
                }
            }
            lblTotalInscritos.setText(
                    "Total de grupos: " + inscritos.size());
            lblCreditos.setText("Total de creditos: " + totalCreditos);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudieron cargar los grupos.\n" + e.getMessage(),
                    "Error al consultar SQL Server",
                    JOptionPane.ERROR_MESSAGE);
        } finally {
            cargando = false;
        }
    }

    private void seleccionarGrupo(JTable seleccionada, JTable otra) {
        if (cargando || cambiandoSeleccion) {
            return;
        }
        int fila = seleccionada.getSelectedRow();
        if (fila < 0) {
            return;
        }
        cambiandoSeleccion = true;
        try {
            otra.clearSelection();
        } finally {
            cambiandoSeleccion = false;
        }
        mostrarHorario(seleccionada);
    }

    private void mostrarHorario(JTable seleccionada) {
        int fila = seleccionada.getSelectedRow();
        if (fila < 0) {
            return;
        }
        int filaModelo = seleccionada.convertRowIndexToModel(fila);
        String codigo = seleccionada.getModel()
                .getValueAt(filaModelo, 0).toString().trim();
        String grupo = seleccionada.getModel()
                .getValueAt(filaModelo, 1).toString().trim();
        String nombre = seleccionada.getModel()
                .getValueAt(filaModelo, 2).toString().trim();

        modeloHorario.setRowCount(0);
        lblGrupoSeleccionado.setText(
                codigo + " - " + grupo + " - " + nombre);

        for (String[] horario : dao.listarHorario(
                periodoSeleccionado(), codigo, grupo)) {
            modeloHorario.addRow(horario);
        }
    }

    private void inscribirGrupo() {
        int fila = tablaDisponibles.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un grupo disponible.");
            return;
        }
        int filaModelo = tablaDisponibles.convertRowIndexToModel(fila);
        String codigo = modeloDisponibles.getValueAt(filaModelo, 0).toString();
        String grupo = modeloDisponibles.getValueAt(filaModelo, 1).toString();
        String nombre = modeloDisponibles.getValueAt(filaModelo, 2).toString();

        int respuesta = JOptionPane.showConfirmDialog(this,
                "Desea inscribir " + codigo + " - " + nombre
                        + " grupo " + grupo + "?",
                "Confirmar inscripcion", JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        String mensaje = dao.inscribir(
                estudianteSeleccionado(), periodoSeleccionado(),
                codigo, grupo);
        boolean correcto = "Grupo inscrito correctamente.".equals(mensaje);
        JOptionPane.showMessageDialog(this, mensaje,
                correcto ? "Inscripcion realizada" : "No se pudo inscribir",
                correcto ? JOptionPane.INFORMATION_MESSAGE
                         : JOptionPane.WARNING_MESSAGE);
        cargarTablas();
    }

    private void retirarGrupo() {
        int fila = tablaInscritos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione un grupo inscrito.");
            return;
        }
        int filaModelo = tablaInscritos.convertRowIndexToModel(fila);
        String codigo = modeloInscritos.getValueAt(filaModelo, 0).toString();
        String grupo = modeloInscritos.getValueAt(filaModelo, 1).toString();
        String nombre = modeloInscritos.getValueAt(filaModelo, 2).toString();

        int respuesta = JOptionPane.showConfirmDialog(this,
                "Desea retirar " + codigo + " - " + nombre
                        + " grupo " + grupo + "?",
                "Confirmar retiro", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        String mensaje = dao.retirarConMensaje(
                estudianteSeleccionado(), periodoSeleccionado(),
                codigo, grupo);
        boolean correcto = "Grupo retirado correctamente.".equals(mensaje);
        JOptionPane.showMessageDialog(this, mensaje,
                correcto ? "Retiro realizado" : "No se pudo retirar",
                correcto ? JOptionPane.INFORMATION_MESSAGE
                         : JOptionPane.WARNING_MESSAGE);
        cargarTablas();
    }
}
