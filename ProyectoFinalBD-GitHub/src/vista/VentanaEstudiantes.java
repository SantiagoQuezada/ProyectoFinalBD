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
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.regex.Pattern;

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
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.RowFilter;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableColumn;
import javax.swing.table.TableRowSorter;

import dao.EstudianteDAO;
import dao.CatalogosEstudianteDAO;
import dao.CatalogosEstudianteDAO.Opcion;
import dao.SiguienteIdEstudianteDAO;
import modelo.Estudiante;

public class VentanaEstudiantes extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color FONDO = new Color(248, 250, 253);
    private static final Color TEXTO = new Color(48, 57, 73);
    private static final Color SECUNDARIO = new Color(112, 122, 140);
    private static final Color VERDE = new Color(220, 240, 232);
    private static final Color VERDE_OSCURO = new Color(48, 111, 84);
    private static final Color SELECCION = new Color(207, 234, 220);
    private static final Color CAMPO_BLOQUEADO = new Color(236, 241, 246);

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JComboBox<Opcion> cmbCarrera;
    private JComboBox<Opcion> cmbCategoria;
    private JComboBox<Opcion> cmbNacionalidad;
    private JTextField txtDireccion;
    private JTextField txtBuscar;

    private JTable tabla;
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> filtro;
    private JLabel lblTotal;

    private final EstudianteDAO dao = new EstudianteDAO();
    private final CatalogosEstudianteDAO catalogosDAO = new CatalogosEstudianteDAO();
    private final Map<String, Estudiante> estudiantesPorId = new HashMap<>();
    private final SiguienteIdEstudianteDAO idDAO = new SiguienteIdEstudianteDAO();

    private boolean editando = false;
    private boolean cargandoTabla = false;

    public VentanaEstudiantes() {
        setTitle("Gestion de Estudiantes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel principal = new JPanel(new BorderLayout(0, 16));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(18, 24, 18, 24));

        JLabel titulo = new JLabel("Gestion de estudiantes");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel("Registro y administracion de estudiantes");
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descripcion.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(descripcion);

        JLabel modulo = new JLabel("MODULO 01");
        modulo.setFont(new Font("SansSerif", Font.BOLD, 13));
        modulo.setForeground(VERDE_OSCURO);

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);
        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(modulo, BorderLayout.EAST);

        PanelRedondeado formulario = new PanelRedondeado(Color.WHITE);
        formulario.setLayout(new BorderLayout(0, 12));
        formulario.setBorder(new EmptyBorder(16, 20, 16, 20));

        JLabel tituloFormulario = new JLabel("Informacion del estudiante");
        tituloFormulario.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloFormulario.setForeground(TEXTO);

        txtId = crearCampo();
        txtNombre = crearCampo();
        txtApellido = crearCampo();
        cmbCarrera = crearCombo();
        cmbCategoria = crearCombo();
        cmbNacionalidad = crearCombo();
        txtDireccion = crearCampo();

        txtId.setEditable(false);
        txtId.setFocusable(false);
        txtId.setBackground(CAMPO_BLOQUEADO);
        txtId.setFont(new Font("SansSerif", Font.BOLD, 15));
        txtId.setToolTipText("Matricula asignada automaticamente por SQL Server");

        JPanel campos = new JPanel(new GridLayout(2, 4, 16, 12));
        campos.setOpaque(false);
        campos.add(grupoCampo("Matricula automatica", txtId));
        campos.add(grupoCampo("Nombre", txtNombre));
        campos.add(grupoCampo("Apellido", txtApellido));
        campos.add(grupoCampo("Carrera", cmbCarrera));
        campos.add(grupoCampo("Categoria de pago", cmbCategoria));
        campos.add(grupoCampo("Nacionalidad", cmbNacionalidad));
        campos.add(grupoCampo("Direccion (opcional)", txtDireccion));

        JLabel ayuda = new JLabel("<html>La matricula no se modifica. "
                + "Selecciona una fila para actualizar o eliminar.</html>");
        ayuda.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ayuda.setForeground(SECUNDARIO);
        campos.add(ayuda);

        formulario.add(tituloFormulario, BorderLayout.NORTH);
        formulario.add(campos, BorderLayout.CENTER);

        JButton btnGuardar = crearBoton("Guardar estudiante", VERDE, VERDE_OSCURO);
        JButton btnActualizar = crearBoton("Actualizar", new Color(222, 237, 252),
                new Color(55, 103, 160));
        JButton btnEliminar = crearBoton("Eliminar", new Color(251, 226, 229),
                new Color(165, 75, 88));
        JButton btnLimpiar = crearBoton("Limpiar campos", new Color(239, 233, 250),
                new Color(112, 89, 151));

        JPanel botones = new JPanel(new GridLayout(1, 4, 14, 0));
        botones.setOpaque(false);
        botones.add(btnGuardar);
        botones.add(btnActualizar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel superior = new JPanel(new BorderLayout(0, 12));
        superior.setOpaque(false);
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);

        PanelRedondeado panelTabla = new PanelRedondeado(Color.WHITE);
        panelTabla.setLayout(new BorderLayout(0, 12));
        panelTabla.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel tituloTabla = new JLabel("Estudiantes registrados");
        tituloTabla.setFont(new Font("SansSerif", Font.BOLD, 19));
        tituloTabla.setForeground(TEXTO);

        txtBuscar = crearCampo();
        txtBuscar.setPreferredSize(new Dimension(300, 36));
        JLabel lblBuscar = new JLabel("Buscar:");
        lblBuscar.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblBuscar.setForeground(SECUNDARIO);

        JPanel buscador = new JPanel(new BorderLayout(10, 0));
        buscador.setOpaque(false);
        buscador.add(lblBuscar, BorderLayout.WEST);
        buscador.add(txtBuscar, BorderLayout.CENTER);

        JPanel cabeceraTabla = new JPanel(new BorderLayout());
        cabeceraTabla.setOpaque(false);
        cabeceraTabla.add(tituloTabla, BorderLayout.WEST);
        cabeceraTabla.add(buscador, BorderLayout.EAST);

        modelo = new DefaultTableModel(new String[] {
                "Matricula", "Nombre", "Apellido", "Carrera",
                "Categoria de pago", "Nacionalidad", "Direccion"
        }, 0) {
            private static final long serialVersionUID = 1L;
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo) {
            private static final long serialVersionUID = 1L;
            @Override
            public String getToolTipText(MouseEvent evento) {
                int fila = rowAtPoint(evento.getPoint());
                int columna = columnAtPoint(evento.getPoint());
                if (fila < 0 || columna < 0) {
                    return null;
                }
                Object dato = getValueAt(fila, columna);
                return dato == null ? null : dato.toString();
            }
        };
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 14));
        tabla.setForeground(TEXTO);
        tabla.setRowHeight(40);
        tabla.setFillsViewportHeight(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setShowVerticalLines(false);
        tabla.setShowHorizontalLines(true);
        tabla.setGridColor(new Color(237, 240, 244));
        tabla.setSelectionBackground(SELECCION);
        tabla.setSelectionForeground(TEXTO);

        int[] proporciones = { 11, 15, 15, 10, 13, 12, 24 };
        for (int i = 0; i < proporciones.length; i++) {
            TableColumn columna = tabla.getColumnModel().getColumn(i);
            columna.setMinWidth(65);
            columna.setPreferredWidth(proporciones[i] * 12);
        }

        DefaultTableCellRenderer renderizador = new DefaultTableCellRenderer() {
            private static final long serialVersionUID = 1L;
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor,
                    boolean seleccionado, boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, seleccionado, foco, fila, columna);
                setBorder(new EmptyBorder(0, 10, 0, 10));
                if (seleccionado) {
                    setBackground(SELECCION);
                } else if (fila % 2 == 0) {
                    setBackground(Color.WHITE);
                } else {
                    setBackground(new Color(247, 249, 252));
                }
                setForeground(TEXTO);
                return this;
            }
        };

        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(renderizador);
        }

        JTableHeader cabecera = tabla.getTableHeader();
        cabecera.setFont(new Font("SansSerif", Font.BOLD, 13));
        cabecera.setBackground(new Color(231, 239, 247));
        cabecera.setForeground(TEXTO);
        cabecera.setPreferredSize(new Dimension(0, 44));
        cabecera.setReorderingAllowed(false);

        filtro = new TableRowSorter<>(modelo);
        tabla.setRowSorter(filtro);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(233, 238, 243)));
        scroll.getViewport().setBackground(Color.WHITE);

        lblTotal = new JLabel("Total de estudiantes: 0");
        lblTotal.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblTotal.setForeground(SECUNDARIO);

        panelTabla.add(cabeceraTabla, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);
        panelTabla.add(lblTotal, BorderLayout.SOUTH);

        JPanel contenido = new JPanel(new BorderLayout(0, 16));
        contenido.setOpaque(false);
        contenido.add(superior, BorderLayout.NORTH);
        contenido.add(panelTabla, BorderLayout.CENTER);
        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(contenido, BorderLayout.CENTER);
        setContentPane(principal);

        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!cargandoTabla && !e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                seleccionar();
            }
        });

        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override public void insertUpdate(DocumentEvent e) { buscar(); }
            @Override public void removeUpdate(DocumentEvent e) { buscar(); }
            @Override public void changedUpdate(DocumentEvent e) { buscar(); }
        });

        cargarCatalogos();
        cargar();
        prepararNuevo();
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setForeground(TEXTO);
        campo.setBackground(new Color(249, 250, 252));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224, 230, 236)),
                new EmptyBorder(8, 11, 8, 11)));
        return campo;
    }

    private JComboBox<Opcion> crearCombo() {
        JComboBox<Opcion> combo = new JComboBox<>();
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        combo.setForeground(TEXTO);
        combo.setBackground(new Color(249, 250, 252));
        combo.setPreferredSize(new Dimension(140, 38));
        combo.setMaximumRowCount(12);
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

    private JButton crearBoton(String titulo, Color fondo, Color colorTexto) {
        JButton boton = new JButton(titulo) {
            private static final long serialVersionUID = 1L;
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
        boton.setFont(new Font("SansSerif", Font.BOLD, 13));
        boton.setPreferredSize(new Dimension(150, 44));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return boton;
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
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 22, 22);
            g2.dispose();
        }
    }

    private void cargarCatalogos() {
        cmbCarrera.removeAllItems();
        cmbCategoria.removeAllItems();
        cmbNacionalidad.removeAllItems();
        try {
            for (Opcion opcion : catalogosDAO.listarCarreras()) {
                cmbCarrera.addItem(opcion);
            }
            for (Opcion opcion : catalogosDAO.listarCategoriasPago()) {
                cmbCategoria.addItem(opcion);
            }
            for (Opcion opcion : catalogosDAO.listarNacionalidades()) {
                cmbNacionalidad.addItem(opcion);
            }
        } catch (IllegalStateException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudieron cargar las listas de la base de datos.\n" + e.getMessage(),
                    "Error de catalogos", JOptionPane.ERROR_MESSAGE);
        }
        cmbCarrera.setSelectedIndex(-1);
        cmbCategoria.setSelectedIndex(-1);
        cmbNacionalidad.setSelectedIndex(-1);
    }

    private String codigoSeleccionado(JComboBox<Opcion> combo) {
        Opcion opcion = (Opcion) combo.getSelectedItem();
        return opcion == null ? "" : opcion.getCodigo();
    }

    private String nombreDelCodigo(JComboBox<Opcion> combo, String codigo) {
        if (codigo == null) {
            return "";
        }
        for (int i = 0; i < combo.getItemCount(); i++) {
            Opcion opcion = combo.getItemAt(i);
            if (opcion.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return opcion.getNombre();
            }
        }
        return codigo.trim();
    }

    private void seleccionarCodigo(JComboBox<Opcion> combo, String codigo) {
        combo.setSelectedIndex(-1);
        if (codigo == null) {
            return;
        }
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).getCodigo().equalsIgnoreCase(codigo.trim())) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void prepararNuevo() {
        editando = false;
        String siguiente = idDAO.obtenerSiguienteId();
        txtId.setText(siguiente == null ? "" : siguiente);
        txtId.setEditable(false);
        txtId.setFocusable(false);
        txtId.setBackground(CAMPO_BLOQUEADO);
        txtNombre.requestFocusInWindow();
    }

    private void buscar() {
        String texto = txtBuscar.getText().trim();
        filtro.setRowFilter(texto.isEmpty()
                ? null : RowFilter.regexFilter("(?i)" + Pattern.quote(texto)));
        actualizarTotal();
    }

    private void actualizarTotal() {
        lblTotal.setText("Mostrando " + tabla.getRowCount()
                + " de " + modelo.getRowCount() + " estudiantes");
    }

    private String valor(int filaModelo, int columna) {
        Object dato = modelo.getValueAt(filaModelo, columna);
        return dato == null ? "" : dato.toString();
    }

    private Estudiante obtenerEstudiante() {
        return new Estudiante(
                txtId.getText().trim(),
                txtNombre.getText().trim(),
                txtApellido.getText().trim(),
                codigoSeleccionado(cmbCarrera),
                codigoSeleccionado(cmbCategoria),
                codigoSeleccionado(cmbNacionalidad),
                txtDireccion.getText().trim());
    }

    private boolean validar() {
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String carrera = codigoSeleccionado(cmbCarrera);
        String categoria = codigoSeleccionado(cmbCategoria);
        String nacionalidad = codigoSeleccionado(cmbNacionalidad);
        String direccion = txtDireccion.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty()
                || carrera.isEmpty() || categoria.isEmpty() || nacionalidad.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Complete nombre, apellido, carrera, categoria de pago y nacionalidad.",
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (nombre.length() > 25 || apellido.length() > 20 || direccion.length() > 200) {
            JOptionPane.showMessageDialog(this,
                    "Revise las longitudes: nombre (25), apellido (20) y direccion (200).",
                    "Datos demasiado largos", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (editando && txtId.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No se encontro la matricula del estudiante.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private void cargar() {
        cargandoTabla = true;
        try {
            tabla.clearSelection();
            modelo.setRowCount(0);
            estudiantesPorId.clear();
            List<Estudiante> estudiantes = dao.listar();
            if (estudiantes != null) {
                for (Estudiante estudiante : estudiantes) {
                    estudiantesPorId.put(estudiante.getIdEstudiante().trim(), estudiante);
                    modelo.addRow(new Object[] {
                            estudiante.getIdEstudiante().trim(),
                            estudiante.getNombre(),
                            estudiante.getApellido(),
                            nombreDelCodigo(cmbCarrera, estudiante.getIdCarrera()),
                            nombreDelCodigo(cmbCategoria, estudiante.getIdCategoriaPago()),
                            nombreDelCodigo(cmbNacionalidad, estudiante.getIdNacionalidad()),
                            estudiante.getDireccion()
                    });
                }
            }
        } finally {
            cargandoTabla = false;
            actualizarTotal();
        }
    }

    private void guardar() {
        if (editando) {
            JOptionPane.showMessageDialog(this,
                    "Estas editando un estudiante. Presiona Limpiar campos para registrar otro.");
            return;
        }
        if (!validar()) {
            return;
        }

        String idGuardado = idDAO.registrar(obtenerEstudiante());

        if (idGuardado != null) {
            JOptionPane.showMessageDialog(this,
                    "Estudiante registrado correctamente.\nMatricula: " + idGuardado);
            cargar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo registrar el estudiante. Verifica los datos y SQL Server.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            prepararNuevo();
        }
    }

    private void actualizar() {
        if (!editando || tabla.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.");
            return;
        }
        if (!validar()) {
            return;
        }

        if (dao.actualizar(obtenerEstudiante())) {
            JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente.");
            cargar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo actualizar el estudiante.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (!editando || tabla.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "Si el estudiante tiene inscripciones registradas, no se podra eliminar.\n"
                + "Si nunca se ha inscrito, pasara a inactivo y dejara de aparecer en las listas.\n\n"
                + "Desea continuar?",
                "Confirmar baja de estudiante", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        EstudianteDAO.ResultadoEliminacion resultado =
                dao.eliminarConResultado(txtId.getText().trim());

        if (resultado == EstudianteDAO.ResultadoEliminacion.TIENE_INSCRIPCIONES) {
            JOptionPane.showMessageDialog(this,
                    "No se puede eliminar este estudiante porque tiene inscripciones registradas.\n"
                    + "El estudiante permanece activo y no se ha modificado ningun dato.",
                    "Estudiante con inscripciones", JOptionPane.WARNING_MESSAGE);
        } else if (resultado == EstudianteDAO.ResultadoEliminacion.INACTIVADO) {
            JOptionPane.showMessageDialog(this,
                    "Estudiante marcado como inactivo.\n"
                    + "Su registro se conserva.");
            cargar();
            limpiar();
        } else if (resultado == EstudianteDAO.ResultadoEliminacion.NO_ENCONTRADO) {
            JOptionPane.showMessageDialog(this,
                    "El estudiante no existe o ya estaba inactivo.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            cargar();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo procesar la solicitud. Comprueba la conexion y la base de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void seleccionar() {
        int filaVista = tabla.getSelectedRow();
        if (filaVista < 0) {
            return;
        }
        int filaModelo = tabla.convertRowIndexToModel(filaVista);
        Estudiante estudiante = estudiantesPorId.get(valor(filaModelo, 0).trim());
        if (estudiante == null) {
            return;
        }
        editando = true;
        txtId.setText(estudiante.getIdEstudiante().trim());
        txtNombre.setText(estudiante.getNombre());
        txtApellido.setText(estudiante.getApellido());
        seleccionarCodigo(cmbCarrera, estudiante.getIdCarrera());
        seleccionarCodigo(cmbCategoria, estudiante.getIdCategoriaPago());
        seleccionarCodigo(cmbNacionalidad, estudiante.getIdNacionalidad());
        txtDireccion.setText(estudiante.getDireccion() == null ? "" : estudiante.getDireccion());
        txtId.setEditable(false);
        txtId.setFocusable(false);
        txtId.setBackground(CAMPO_BLOQUEADO);
    }

    private void limpiar() {
        editando = false;
        tabla.clearSelection();
        txtNombre.setText("");
        txtApellido.setText("");
        cmbCarrera.setSelectedIndex(-1);
        cmbCategoria.setSelectedIndex(-1);
        cmbNacionalidad.setSelectedIndex(-1);
        txtDireccion.setText("");
        prepararNuevo();
    }
}
