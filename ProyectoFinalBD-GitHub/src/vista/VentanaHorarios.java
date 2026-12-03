
package vista;

import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.*;

import dao.HorarioGrupoDAO;

public class VentanaHorarios extends JFrame {

    private static final Color FONDO =
            new Color(248, 250, 253);

    private static final Color TEXTO =
            new Color(48, 57, 73);

    private static final Color SECUNDARIO =
            new Color(112, 122, 140);

    private static final Color NARANJA =
            new Color(252, 234, 219);

    private static final Color NARANJA_TEXTO =
            new Color(174, 113, 77);

    private JComboBox<String> cmbPeriodo;
    private JComboBox<String> cmbGrupo;
    private JComboBox<String> cmbDia;

    private JTextField txtInicio;
    private JTextField txtFin;

    private JLabel lblHorario;
    private JLabel lblGrupo;
    private JLabel lblTotal;

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private ArrayList<String[]> grupos =
            new ArrayList<>();

    private final HorarioGrupoDAO dao =
            new HorarioGrupoDAO();

    private boolean cargando = false;

    private String periodoGruposCargado;

    public VentanaHorarios() {

        setTitle("Administracion de Horarios");

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel principal = new JPanel(
                new BorderLayout(0, 16));

        principal.setBackground(FONDO);

        principal.setBorder(
                new EmptyBorder(18, 25, 18, 25));


        JLabel titulo = new JLabel(
                "Administracion de horarios");

        titulo.setFont(new Font(
                "SansSerif", Font.BOLD, 28));

        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Organizacion de los horarios "
                + "de grupos academicos");

        descripcion.setFont(new Font(
                "SansSerif", Font.PLAIN, 14));

        descripcion.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(
                new GridLayout(2, 1, 0, 4));

        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(descripcion);

        JLabel modulo = new JLabel("MODULO 03");

        modulo.setFont(new Font(
                "SansSerif", Font.BOLD, 13));

        modulo.setForeground(NARANJA_TEXTO);

        JPanel encabezado = new JPanel(
                new BorderLayout());

        encabezado.setOpaque(false);

        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(modulo, BorderLayout.EAST);


        PanelRedondeado formulario =
                new PanelRedondeado(Color.WHITE);

        formulario.setLayout(
                new BorderLayout(0, 15));

        formulario.setBorder(
                new EmptyBorder(20, 22, 20, 22));

        JLabel tituloFormulario = new JLabel(
                "Informacion del horario");

        tituloFormulario.setFont(new Font(
                "SansSerif", Font.BOLD, 18));

        tituloFormulario.setForeground(TEXTO);

        cmbPeriodo = crearCombo();
        cmbGrupo = crearCombo();

        cmbDia = crearCombo();

        cmbDia.setModel(new DefaultComboBoxModel<>(
                new String[] {
                    "Lunes",
                    "Martes",
                    "Miercoles",
                    "Jueves",
                    "Viernes",
                    "Sabado",
                    "Domingo"
                }
        ));

        txtInicio = crearCampo();
        txtFin = crearCampo();

        txtInicio.setToolTipText(
                "Ejemplo: 08:00");

        txtFin.setToolTipText(
                "Ejemplo: 10:00");

        JPanel campos = new JPanel(
                new GridLayout(2, 3, 18, 16));

        campos.setOpaque(false);

        campos.add(grupoCampo(
                "Periodo academico", cmbPeriodo));

        campos.add(grupoCampo(
                "Grupo de asignatura", cmbGrupo));

        campos.add(grupoCampo(
                "Dia de la semana", cmbDia));

        campos.add(grupoCampo(
                "Hora de inicio (HH:mm)", txtInicio));

        campos.add(grupoCampo(
                "Hora de finalizacion (HH:mm)", txtFin));

        JLabel ayuda = new JLabel(
                "<html>Ejemplo: de 08:00 a 10:00. "
                + "Selecciona un horario en la tabla "
                + "para eliminarlo.</html>");

        ayuda.setFont(new Font(
                "SansSerif", Font.PLAIN, 13));

        ayuda.setForeground(SECUNDARIO);

        campos.add(ayuda);

        formulario.add(
                tituloFormulario, BorderLayout.NORTH);

        formulario.add(campos, BorderLayout.CENTER);


        PanelRedondeado panelCondensado =
                new PanelRedondeado(
                        new Color(255, 245, 235));

        panelCondensado.setLayout(
                new BorderLayout(12, 4));

        panelCondensado.setBorder(
                new EmptyBorder(14, 20, 14, 20));

        JLabel textoCondensado = new JLabel(
                "Horario condensado");

        textoCondensado.setFont(new Font(
                "SansSerif", Font.BOLD, 13));

        textoCondensado.setForeground(NARANJA_TEXTO);

        lblHorario = new JLabel(
                "Sin horario asignado");

        lblHorario.setFont(new Font(
                "SansSerif", Font.BOLD, 20));

        lblHorario.setForeground(TEXTO);

        lblGrupo = new JLabel(
                "Selecciona un grupo");

        lblGrupo.setFont(new Font(
                "SansSerif", Font.PLAIN, 13));

        lblGrupo.setForeground(SECUNDARIO);

        JPanel infoCondensado = new JPanel(
                new GridLayout(3, 1, 0, 5));

        infoCondensado.setOpaque(false);

        infoCondensado.add(textoCondensado);
        infoCondensado.add(lblHorario);
        infoCondensado.add(lblGrupo);

        panelCondensado.add(
                infoCondensado, BorderLayout.CENTER);


        JButton btnAgregar = crearBoton(
                "Agregar horario",
                new Color(220, 240, 232),
                new Color(48, 111, 84));

        JButton btnEliminar = crearBoton(
                "Eliminar horario seleccionado",
                new Color(251, 226, 229),
                new Color(165, 75, 88));

        JButton btnActualizar = crearBoton(
                "Actualizar lista",
                new Color(222, 237, 252),
                new Color(55, 103, 160));

        JButton btnLimpiar = crearBoton(
                "Limpiar horas",
                NARANJA,
                NARANJA_TEXTO);

        JPanel botones = new JPanel(
                new GridLayout(1, 4, 14, 0));

        botones.setOpaque(false);

        botones.add(btnAgregar);
        botones.add(btnEliminar);
        botones.add(btnActualizar);
        botones.add(btnLimpiar);

        JPanel superior = new JPanel(
                new BorderLayout(0, 12));

        superior.setOpaque(false);

        JPanel formularioYHorario = new JPanel(
                new BorderLayout(0, 12));

        formularioYHorario.setOpaque(false);

        formularioYHorario.add(
                formulario, BorderLayout.CENTER);

        formularioYHorario.add(
                panelCondensado, BorderLayout.SOUTH);

        superior.add(
                formularioYHorario, BorderLayout.CENTER);

        superior.add(
                botones, BorderLayout.SOUTH);


        PanelRedondeado panelTabla =
                new PanelRedondeado(Color.WHITE);

        panelTabla.setLayout(
                new BorderLayout(0, 12));

        panelTabla.setBorder(
                new EmptyBorder(18, 20, 18, 20));

        JLabel tituloTabla = new JLabel(
                "Horarios registrados");

        tituloTabla.setFont(new Font(
                "SansSerif", Font.BOLD, 19));

        tituloTabla.setForeground(TEXTO);

        lblTotal = new JLabel(
                "Total: 0 horarios");

        lblTotal.setFont(new Font(
                "SansSerif", Font.PLAIN, 13));

        lblTotal.setForeground(SECUNDARIO);

        JPanel cabeceraTabla = new JPanel(
                new BorderLayout());

        cabeceraTabla.setOpaque(false);

        cabeceraTabla.add(
                tituloTabla, BorderLayout.WEST);

        cabeceraTabla.add(
                lblTotal, BorderLayout.EAST);

        modeloTabla = new DefaultTableModel(
                new String[] {
                    "Dia ID",
                    "Dia de la semana",
                    "Hora de inicio",
                    "Hora de finalizacion"
                }, 0) {

            @Override
            public boolean isCellEditable(
                    int fila, int columna) {

                return false;
            }
        };

        tabla = new JTable(modeloTabla);

        tabla.setFont(new Font(
                "SansSerif", Font.PLAIN, 14));

        tabla.setForeground(TEXTO);
        tabla.setRowHeight(42);
        tabla.setFillsViewportHeight(true);


        tabla.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS);

        tabla.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tabla.setShowVerticalLines(false);
        tabla.setShowHorizontalLines(true);

        tabla.setGridColor(
                new Color(237, 240, 244));

        tabla.setSelectionBackground(
                new Color(252, 234, 219));

        tabla.setSelectionForeground(TEXTO);

        int[] anchos = {
            100, 360, 300, 300
        };

        for (int i = 0; i < anchos.length; i++) {

            TableColumn columna =
                    tabla.getColumnModel().getColumn(i);

            columna.setPreferredWidth(anchos[i]);
            columna.setMinWidth(70);
        }

        DefaultTableCellRenderer renderizador =
                new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable t,
                    Object valor,
                    boolean seleccionado,
                    boolean foco,
                    int fila,
                    int columna) {

                super.getTableCellRendererComponent(
                        t, valor, seleccionado,
                        foco, fila, columna);

                setBorder(
                        new EmptyBorder(0, 14, 0, 14));

                if (seleccionado) {

                    setBackground(
                            new Color(252, 234, 219));

                } else if (fila % 2 == 0) {

                    setBackground(Color.WHITE);

                } else {

                    setBackground(
                            new Color(247, 249, 252));
                }

                setForeground(TEXTO);
                return this;
            }
        };

        for (int i = 0;
                i < tabla.getColumnCount(); i++) {

            tabla.getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(renderizador);
        }

        JTableHeader cabecera =
                tabla.getTableHeader();

        cabecera.setFont(new Font(
                "SansSerif", Font.BOLD, 13));

        cabecera.setBackground(
                new Color(252, 239, 227));

        cabecera.setForeground(TEXTO);

        cabecera.setPreferredSize(
                new Dimension(0, 45));

        cabecera.setReorderingAllowed(false);

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(233, 238, 243)));

        scroll.getViewport().setBackground(Color.WHITE);

        panelTabla.add(
                cabeceraTabla, BorderLayout.NORTH);

        panelTabla.add(
                scroll, BorderLayout.CENTER);


        JPanel contenido = new JPanel(
                new BorderLayout(0, 16));

        contenido.setOpaque(false);

        contenido.add(superior, BorderLayout.NORTH);
        contenido.add(panelTabla, BorderLayout.CENTER);

        principal.add(
                encabezado, BorderLayout.NORTH);

        principal.add(
                contenido, BorderLayout.CENTER);

        setContentPane(principal);


        cmbPeriodo.addActionListener(e -> {

            if (!cargando) {
                cargarGrupos();
            }
        });

        cmbGrupo.addActionListener(e -> {

            if (!cargando) {
                cargarHorarios();
            }
        });

        btnAgregar.addActionListener(e ->
                agregarHorario());

        btnEliminar.addActionListener(e ->
                eliminarHorario());

        btnActualizar.addActionListener(e ->
                cargarGrupos());

        btnLimpiar.addActionListener(e -> {

            txtInicio.setText("");
            txtFin.setText("");
            tabla.clearSelection();
        });

        tabla.getSelectionModel()
                .addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && tabla.getSelectedRow() >= 0) {

                seleccionarHorario();
            }
        });

        cargarPeriodos();
    }


    private JTextField crearCampo() {

        JTextField campo = new JTextField();

        campo.setFont(new Font(
                "SansSerif", Font.PLAIN, 14));

        campo.setForeground(TEXTO);

        campo.setBackground(
                new Color(249, 250, 252));

        campo.setBorder(
                BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(
                            new Color(224, 230, 236)),
                    new EmptyBorder(9, 12, 9, 12)));

        return campo;
    }

    private JComboBox<String> crearCombo() {

        JComboBox<String> combo =
                new JComboBox<>();

        combo.setFont(new Font(
                "SansSerif", Font.PLAIN, 14));

        combo.setBackground(
                new Color(249, 250, 252));

        combo.setForeground(TEXTO);

        return combo;
    }

    private JPanel grupoCampo(
            String titulo, JComponent campo) {

        JPanel panel = new JPanel(
                new BorderLayout(0, 6));

        panel.setOpaque(false);

        JLabel etiqueta = new JLabel(titulo);

        etiqueta.setFont(new Font(
                "SansSerif", Font.BOLD, 12));

        etiqueta.setForeground(SECUNDARIO);

        panel.add(etiqueta, BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);

        return panel;
    }

    private JButton crearBoton(
            String texto,
            Color fondo,
            Color colorTexto) {

        JButton boton = new JButton(texto) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(
                        getModel().isPressed()
                        ? fondo.darker()
                        : fondo);

                g2.fillRoundRect(
                        0, 0,
                        getWidth(), getHeight(),
                        18, 18);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setOpaque(false);

        boton.setForeground(colorTexto);

        boton.setFont(new Font(
                "SansSerif", Font.BOLD, 13));

        boton.setPreferredSize(
                new Dimension(150, 45));

        boton.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR));

        return boton;
    }

    private static class PanelRedondeado
            extends JPanel {

        private final Color color;

        public PanelRedondeado(Color color) {
            this.color = color;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(color);

            g2.fillRoundRect(
                    0, 0,
                    getWidth(), getHeight(),
                    22, 22);

            g2.dispose();

            super.paintComponent(g);
        }
    }


    private void cargarPeriodos() {

        cargando = true;

        cmbPeriodo.removeAllItems();

        for (String periodo : dao.listarPeriodos()) {
            cmbPeriodo.addItem(periodo);
        }

        cargando = false;

        cargarGrupos();
    }

    private void cargarGrupos() {

        String periodo =
                (String) cmbPeriodo.getSelectedItem();

        String[] grupoAnterior = null;

        if (periodo != null
                && periodo.equals(periodoGruposCargado)) {
            grupoAnterior = obtenerGrupo();
        }

        cargando = true;

        cmbGrupo.removeAllItems();
        grupos.clear();

        if (periodo != null) {

            grupos = dao.listarGrupos(periodo);

            for (String[] grupo : grupos) {

                cmbGrupo.addItem(
                        grupo[0] + " - "
                        + grupo[1] + " - "
                        + grupo[2]);
            }

            if (grupoAnterior != null) {

                for (int i = 0; i < grupos.size(); i++) {

                    String[] grupoActual = grupos.get(i);

                    if (grupoAnterior[0].equals(grupoActual[0])
                            && grupoAnterior[1].equals(grupoActual[1])) {

                        cmbGrupo.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }

        periodoGruposCargado = periodo;
        cargando = false;

        cargarHorarios();
    }

    private String[] obtenerGrupo() {

        int indice = cmbGrupo.getSelectedIndex();

        if (indice < 0 || indice >= grupos.size()) {
            return null;
        }

        return grupos.get(indice);
    }

    private void cargarHorarios() {

        modeloTabla.setRowCount(0);

        lblHorario.setText(
                "Sin horario asignado");

        lblGrupo.setText("Selecciona un grupo");

        String periodo =
                (String) cmbPeriodo.getSelectedItem();

        String[] grupo = obtenerGrupo();

        if (periodo == null || grupo == null) {

            lblTotal.setText("Total: 0 horarios");
            return;
        }

        lblGrupo.setText(
                grupo[0] + " - "
                + grupo[1] + " - "
                + grupo[2]);

        if (grupo[3] != null
                && !grupo[3].trim().isEmpty()) {

            lblHorario.setText(grupo[3].trim());
        }

        ArrayList<String[]> horarios =
                dao.listarHorarios(
                        periodo, grupo[0], grupo[1]);

        for (String[] horario : horarios) {
            modeloTabla.addRow(horario);
        }

        lblTotal.setText(
                "Total: " + horarios.size() + " horarios");
    }


    private void seleccionarHorario() {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            return;
        }

        int filaModelo =
                tabla.convertRowIndexToModel(fila);

        int dia = Integer.parseInt(
                modeloTabla.getValueAt(
                        filaModelo, 0).toString());

        String inicio = modeloTabla.getValueAt(
                filaModelo, 2).toString();

        String fin = modeloTabla.getValueAt(
                filaModelo, 3).toString();

        if (dia >= 1 && dia <= 7) {
            cmbDia.setSelectedIndex(dia - 1);
        }

        txtInicio.setText(
                formatearHora(inicio));

        txtFin.setText(
                formatearHora(fin));
    }

    private String formatearHora(String hora) {

        try {

            return LocalTime.parse(hora).format(
                    DateTimeFormatter.ofPattern("HH:mm"));

        } catch (Exception e) {
            return hora;
        }
    }


    private void agregarHorario() {

        String periodo =
                (String) cmbPeriodo.getSelectedItem();

        String[] grupo = obtenerGrupo();

        if (periodo == null || grupo == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un periodo y un grupo.");
            return;
        }

        LocalTime inicio;
        LocalTime fin;

        try {

            inicio = LocalTime.parse(
                    txtInicio.getText().trim());

            fin = LocalTime.parse(
                    txtFin.getText().trim());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Introduzca las horas en formato HH:mm. "
                    + "Ejemplo: 08:00");
            return;
        }

        if (!inicio.isBefore(fin)) {

            JOptionPane.showMessageDialog(
                    this,
                    "La hora de inicio debe ser "
                    + "menor que la hora final.");
            return;
        }

        int dia = cmbDia.getSelectedIndex() + 1;

        if (dia < 1) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un dia.");
            return;
        }

        boolean resultado = dao.insertar(
                periodo,
                grupo[0],
                grupo[1],
                dia,
                inicio.toString(),
                fin.toString());

        if (resultado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Horario agregado correctamente.");

            txtInicio.setText("");
            txtFin.setText("");

            cargarGrupos();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo agregar el horario.");
        }
    }


    private void eliminarHorario() {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un horario de la tabla.");
            return;
        }

        String periodo =
                (String) cmbPeriodo.getSelectedItem();

        String[] grupo = obtenerGrupo();

        if (periodo == null || grupo == null) {
            return;
        }

        int filaModelo =
                tabla.convertRowIndexToModel(fila);

        int dia = Integer.parseInt(
                modeloTabla.getValueAt(
                        filaModelo, 0).toString());

        String inicio = modeloTabla.getValueAt(
                filaModelo, 2).toString();

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "Desea eliminar el horario seleccionado?",
                "Confirmar eliminacion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        boolean resultado = dao.eliminar(
                periodo,
                grupo[0],
                grupo[1],
                dia,
                inicio);

        if (resultado) {

            JOptionPane.showMessageDialog(
                    this,
                    "Horario eliminado correctamente.");

            txtInicio.setText("");
            txtFin.setText("");

            cargarGrupos();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo eliminar el horario.");
        }
    }
}
