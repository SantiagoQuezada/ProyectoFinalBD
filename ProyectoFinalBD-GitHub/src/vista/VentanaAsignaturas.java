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
import java.util.regex.Pattern;

import javax.swing.BorderFactory;
import javax.swing.JButton;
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

import dao.AsignaturaDAO;
import dao.SiguienteCodigoAsignaturaDAO;
import modelo.Asignatura;

public class VentanaAsignaturas extends JFrame {

    private static final Color FONDO = new Color(248, 250, 253);
    private static final Color TEXTO = new Color(48, 57, 73);
    private static final Color SECUNDARIO = new Color(112, 122, 140);
    private static final Color LILA = new Color(235, 228, 250);
    private static final Color LILA_OSCURO = new Color(112, 89, 151);
    private static final Color CODIGO_BLOQUEADO = new Color(240, 237, 248);

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtCreditos;
    private JTextField txtTeoricas;
    private JTextField txtPracticas;
    private JTextField txtBuscar;

    private JTable tabla;
    private DefaultTableModel modelo;
    private TableRowSorter<DefaultTableModel> filtro;
    private JLabel lblTotal;
    private JLabel lblModo;

    private final AsignaturaDAO dao = new AsignaturaDAO();
    private final SiguienteCodigoAsignaturaDAO codigoDAO =
            new SiguienteCodigoAsignaturaDAO();

    private boolean editando = false;

    public VentanaAsignaturas() {
        setTitle("Gestion de Asignaturas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        JPanel principal = new JPanel(new BorderLayout(0, 16));
        principal.setBackground(FONDO);
        principal.setBorder(new EmptyBorder(18, 24, 18, 24));

        // Encabezado.
        JLabel titulo = new JLabel("Gestion de asignaturas");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 28));
        titulo.setForeground(TEXTO);

        JLabel descripcion = new JLabel(
                "Registro y administracion de materias academicas");
        descripcion.setFont(new Font("SansSerif", Font.PLAIN, 14));
        descripcion.setForeground(SECUNDARIO);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(titulo);
        textos.add(descripcion);

        JLabel modulo = new JLabel("MODULO 02");
        modulo.setFont(new Font("SansSerif", Font.BOLD, 13));
        modulo.setForeground(LILA_OSCURO);

        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setOpaque(false);
        encabezado.add(textos, BorderLayout.WEST);
        encabezado.add(modulo, BorderLayout.EAST);

        // Formulario.
        PanelRedondeado formulario = new PanelRedondeado(Color.WHITE);
        formulario.setLayout(new BorderLayout(0, 14));
        formulario.setBorder(new EmptyBorder(18, 22, 18, 22));

        JLabel tituloFormulario = new JLabel("Informacion de la asignatura");
        tituloFormulario.setFont(new Font("SansSerif", Font.BOLD, 18));
        tituloFormulario.setForeground(TEXTO);

        txtCodigo = crearCampo();
        txtNombre = crearCampo();
        txtCreditos = crearCampo();
        txtTeoricas = crearCampo();
        txtPracticas = crearCampo();

        // No se edita el codigo, ni al crear ni al actualizar.
        txtCodigo.setEditable(false);
        txtCodigo.setFocusable(false);
        txtCodigo.setBackground(CODIGO_BLOQUEADO);
        txtCodigo.setFont(new Font("SansSerif", Font.BOLD, 15));
        txtCodigo.setToolTipText("Codigo asignado automaticamente");

        JPanel campos = new JPanel(new GridLayout(2, 3, 18, 14));
        campos.setOpaque(false);
        campos.add(grupoCampo("Codigo automatico", txtCodigo));
        campos.add(grupoCampo("Nombre de asignatura", txtNombre));
        campos.add(grupoCampo("Creditos", txtCreditos));
        campos.add(grupoCampo("Horas teoricas", txtTeoricas));
        campos.add(grupoCampo("Horas practicas", txtPracticas));

        lblModo = new JLabel("Codigo bloqueado. Selecciona una fila para editar.");
        lblModo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblModo.setForeground(SECUNDARIO);
        campos.add(lblModo);

        formulario.add(tituloFormulario, BorderLayout.NORTH);
        formulario.add(campos, BorderLayout.CENTER);

        // Botones.
        JButton btnGuardar = crearBoton("Guardar asignatura",
                new Color(220, 240, 232), new Color(48, 111, 84));
        JButton btnActualizar = crearBoton("Actualizar",
                new Color(222, 237, 252), new Color(55, 103, 160));
        JButton btnEliminar = crearBoton("Eliminar",
                new Color(251, 226, 229), new Color(165, 75, 88));
        JButton btnLimpiar = crearBoton("Limpiar campos", LILA, LILA_OSCURO);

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

        // Tabla de asignaturas.
        PanelRedondeado panelTabla = new PanelRedondeado(Color.WHITE);
        panelTabla.setLayout(new BorderLayout(0, 12));
        panelTabla.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel tituloTabla = new JLabel("Asignaturas registradas");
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
                "Codigo", "Nombre de asignatura", "Creditos",
                "Horas teoricas", "Horas practicas"
        }, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo) {
            @Override
            public String getToolTipText(MouseEvent e) {
                int fila = rowAtPoint(e.getPoint());
                int columna = columnAtPoint(e.getPoint());
                if (fila < 0 || columna < 0) {
                    return null;
                }
                Object valor = getValueAt(fila, columna);
                return valor == null ? null : valor.toString();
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
        tabla.setSelectionBackground(new Color(226, 217, 247));
        tabla.setSelectionForeground(TEXTO);

        int[] anchos = { 180, 500, 150, 180, 180 };
        for (int i = 0; i < anchos.length; i++) {
            TableColumn columna = tabla.getColumnModel().getColumn(i);
            columna.setMinWidth(85);
            columna.setPreferredWidth(anchos[i]);
        }

        DefaultTableCellRenderer renderizador = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object valor, boolean seleccionado,
                    boolean foco, int fila, int columna) {

                super.getTableCellRendererComponent(
                        t, valor, seleccionado, foco, fila, columna);
                setBorder(new EmptyBorder(0, 12, 0, 12));
                if (seleccionado) {
                    setBackground(new Color(226, 217, 247));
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
        cabecera.setBackground(new Color(237, 231, 249));
        cabecera.setForeground(TEXTO);
        cabecera.setPreferredSize(new Dimension(0, 44));
        cabecera.setReorderingAllowed(false);

        filtro = new TableRowSorter<>(modelo);
        tabla.setRowSorter(filtro);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(
                new Color(233, 238, 243)));
        scroll.getViewport().setBackground(Color.WHITE);

        lblTotal = new JLabel("Total de asignaturas: 0");
        lblTotal.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lblTotal.setForeground(SECUNDARIO);

        panelTabla.add(cabeceraTabla, BorderLayout.NORTH);
        panelTabla.add(scroll, BorderLayout.CENTER);
        panelTabla.add(lblTotal, BorderLayout.SOUTH);

        // Distribucion fija, sin divisor arrastrable.
        JPanel contenido = new JPanel(new BorderLayout(0, 16));
        contenido.setOpaque(false);
        contenido.add(superior, BorderLayout.NORTH);
        contenido.add(panelTabla, BorderLayout.CENTER);

        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(contenido, BorderLayout.CENTER);
        setContentPane(principal);

        // Eventos.
        btnGuardar.addActionListener(e -> guardar());
        btnActualizar.addActionListener(e -> actualizar());
        btnEliminar.addActionListener(e -> eliminar());
        btnLimpiar.addActionListener(e -> limpiar());

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabla.getSelectedRow() >= 0) {
                seleccionar();
            }
        });

        txtBuscar.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                buscar();
            }
            @Override
            public void removeUpdate(DocumentEvent e) {
                buscar();
            }
            @Override
            public void changedUpdate(DocumentEvent e) {
                buscar();
            }
        });

        cargar();
        prepararNueva();
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("SansSerif", Font.PLAIN, 14));
        campo.setForeground(TEXTO);
        campo.setBackground(new Color(249, 250, 252));
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(224, 230, 236)),
                new EmptyBorder(8, 12, 8, 12)));
        return campo;
    }

    private JPanel grupoCampo(String titulo, JTextField campo) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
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
        boton.setPreferredSize(new Dimension(160, 45));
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

    // Codigo nuevo de vista previa, sin habilitar su edicion.
    private void prepararNueva() {
        editando = false;
        String siguiente = codigoDAO.obtenerSiguienteCodigo();
        txtCodigo.setText(siguiente == null ? "" : siguiente);
        txtCodigo.setEditable(false);
        txtCodigo.setFocusable(false);
        txtCodigo.setBackground(CODIGO_BLOQUEADO);
        lblModo.setText("Codigo automatico. Listo para crear otra asignatura.");
        txtNombre.requestFocusInWindow();
    }

    private void buscar() {
        String texto = txtBuscar.getText().trim();
        if (texto.isEmpty()) {
            filtro.setRowFilter(null);
        } else {
            filtro.setRowFilter(RowFilter.regexFilter(
                    "(?i)" + Pattern.quote(texto)));
        }
        actualizarTotal();
    }

    private void actualizarTotal() {
        lblTotal.setText("Mostrando " + tabla.getRowCount()
                + " de " + modelo.getRowCount() + " asignaturas");
    }

    private String valor(int fila, int columna) {
        Object dato = modelo.getValueAt(fila, columna);
        return dato == null ? "" : dato.toString();
    }

    private Asignatura obtenerAsignatura() {
        return new Asignatura(
                txtCodigo.getText().trim(),
                txtNombre.getText().trim(),
                Integer.parseInt(txtCreditos.getText().trim()),
                Integer.parseInt(txtTeoricas.getText().trim()),
                Integer.parseInt(txtPracticas.getText().trim()));
    }

    // SQL Server: Nombre VARCHAR(30) y numeros TINYINT (0 a 255).
    private boolean validar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()
                || txtCreditos.getText().trim().isEmpty()
                || txtTeoricas.getText().trim().isEmpty()
                || txtPracticas.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.",
                    "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        if (nombre.length() > 30) {
            JOptionPane.showMessageDialog(this,
                    "El nombre de asignatura admite hasta 30 caracteres.",
                    "Nombre demasiado largo", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        try {
            int creditos = Integer.parseInt(txtCreditos.getText().trim());
            int teoricas = Integer.parseInt(txtTeoricas.getText().trim());
            int practicas = Integer.parseInt(txtPracticas.getText().trim());

            if (creditos < 1 || creditos > 255
                    || teoricas < 0 || teoricas > 255
                    || practicas < 0 || practicas > 255) {
                JOptionPane.showMessageDialog(this,
                        "Creditos: de 1 a 255. Horas: de 0 a 255.",
                        "Valores fuera de rango", JOptionPane.WARNING_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Los creditos y las horas deben ser numeros enteros.",
                    "Valores invalidos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void cargar() {
        modelo.setRowCount(0);
        for (Asignatura asignatura : dao.listar()) {
            modelo.addRow(new Object[] {
                    asignatura.getCodigoAsignatura(),
                    asignatura.getNombre(),
                    asignatura.getCreditos(),
                    asignatura.getHorasTeoricas(),
                    asignatura.getHorasPracticas()
            });
        }
        actualizarTotal();
    }

    private void guardar() {
        if (editando) {
            JOptionPane.showMessageDialog(this,
                    "Estas editando una asignatura. Presiona Limpiar campos "
                    + "para registrar una nueva.");
            return;
        }
        if (!validar()) {
            return;
        }

        // No confiar en la vista previa: SQL Server asigna el codigo final.
        String codigoGuardado = codigoDAO.registrar(obtenerAsignatura());
        if (codigoGuardado != null) {
            JOptionPane.showMessageDialog(this,
                    "Asignatura registrada correctamente.\nCodigo: "
                    + codigoGuardado);
            limpiar();
            cargar();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar la asignatura. Revise SQL Server "
                    + "y los datos ingresados.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            prepararNueva();
        }
    }

    private void actualizar() {
        if (!editando || tabla.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una asignatura de la tabla.");
            return;
        }
        if (!validar()) {
            return;
        }

        if (dao.actualizar(obtenerAsignatura())) {
            JOptionPane.showMessageDialog(this,
                    "Asignatura actualizada correctamente.");
            limpiar();
            cargar();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar la asignatura.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        if (!editando || tabla.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this,
                    "Seleccione una asignatura de la tabla.");
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "Desea eliminar la asignatura seleccionada?",
                "Confirmar eliminacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        if (dao.eliminar(txtCodigo.getText().trim())) {
            JOptionPane.showMessageDialog(this,
                    "Asignatura eliminada correctamente.");
            limpiar();
            cargar();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo eliminar la asignatura. "
                    + "Compruebe si tiene grupos relacionados.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void seleccionar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            return;
        }
        int filaModelo = tabla.convertRowIndexToModel(fila);
        editando = true;
        txtCodigo.setText(valor(filaModelo, 0));
        txtNombre.setText(valor(filaModelo, 1));
        txtCreditos.setText(valor(filaModelo, 2));
        txtTeoricas.setText(valor(filaModelo, 3));
        txtPracticas.setText(valor(filaModelo, 4));
        txtCodigo.setEditable(false);
        txtCodigo.setFocusable(false);
        txtCodigo.setBackground(CODIGO_BLOQUEADO);
        lblModo.setText("Editando: " + txtCodigo.getText().trim()
                + ". El codigo no se puede modificar.");
    }

    private void limpiar() {
        editando = false;
        tabla.clearSelection();
        txtNombre.setText("");
        txtCreditos.setText("");
        txtTeoricas.setText("");
        txtPracticas.setText("");
        prepararNueva();
    }
}
