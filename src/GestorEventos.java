/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USUARIO
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GestorEventos extends JFrame {
    private JTable tablaEventos;
    private DefaultTableModel modeloTabla;
    private JSpinner spinnerFecha;
    private JSpinner spinnerHora;
    private JTextField txtDescripcion;
    private JButton btnAgregar;
    private JButton btnEliminar;
    private JButton btnSalir;

    public GestorEventos() {
        configurarVentana();
        inicializarComponentes();
        configurarLayout();
        agregarEventListeners();
    }

    private void configurarVentana() {
        setTitle("Gestor de Eventos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    private void inicializarComponentes() {
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Fecha");
        modeloTabla.addColumn("Hora");
        modeloTabla.addColumn("Descripción");
        
        tablaEventos = new JTable(modeloTabla);
        tablaEventos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        SpinnerDateModel fechaModel = new SpinnerDateModel();
        spinnerFecha = new JSpinner(fechaModel);
        JSpinner.DateEditor fechaEditor = new JSpinner.DateEditor(spinnerFecha, "dd/MM/yyyy");
        spinnerFecha.setEditor(fechaEditor);
        
        SpinnerDateModel horaModel = new SpinnerDateModel();
        spinnerHora = new JSpinner(horaModel);
        JSpinner.DateEditor horaEditor = new JSpinner.DateEditor(spinnerHora, "HH:mm");
        spinnerHora.setEditor(horaEditor);
        
        txtDescripcion = new JTextField(20);
        
        btnAgregar = new JButton("Agregar");
        btnEliminar = new JButton("Eliminar seleccionado");
        btnSalir = new JButton("Salir");
    }

    private void configurarLayout() {
        JPanel panelEntrada = new JPanel(new GridLayout(3, 2, 5, 5));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Nuevo Evento"));
        panelEntrada.add(new JLabel("Fecha:"));
        panelEntrada.add(spinnerFecha);
        panelEntrada.add(new JLabel("Hora:"));
        panelEntrada.add(spinnerHora);
        panelEntrada.add(new JLabel("Descripción:"));
        panelEntrada.add(txtDescripcion);
        
        JScrollPane scrollPane = new JScrollPane(tablaEventos);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Eventos Registrados"));
        
        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnSalir);
        
        add(panelEntrada, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void agregarEventListeners() {
        btnAgregar.addActionListener(e -> agregarEvento());
        btnEliminar.addActionListener(e -> eliminarEvento());
        btnSalir.addActionListener(e -> salir());
    }

    private void agregarEvento() {
        String descripcion = txtDescripcion.getText().trim();
        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La descripción no puede estar vacía", "Validación", JOptionPane.WARNING_MESSAGE);
            txtDescripcion.requestFocus();
            return;
        }
        
        try {
            Date fecha = (Date) spinnerFecha.getValue();
            SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
            String fechaStr = formatoFecha.format(fecha);
            
            Date hora = (Date) spinnerHora.getValue();
            SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
            String horaStr = formatoHora.format(hora);
            
            modeloTabla.addRow(new Object[]{fechaStr, horaStr, descripcion});
            txtDescripcion.setText("");
            txtDescripcion.requestFocus();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al procesar fecha/hora", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarEvento() {
        int filaSeleccionada = tablaEventos.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un evento primero", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Eliminar el evento seleccionado?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            modeloTabla.removeRow(filaSeleccionada);
        }
    }

    private void salir() {
        dispose();
    }
}