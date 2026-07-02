/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectoa2026;

import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.io.FileReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import javax.swing.table.DefaultTableModel;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 *
 * @author hugoarchila
 */
public class CitaMedicaSecretaria extends javax.swing.JFrame {

    /**
     * Creates new form CitaMedica
     */
    public Cita cMedica;

    public CitaMedicaSecretaria() {
        initComponents();
        llenarTabla();
        jComboBox1.removeAllItems();
        jComboBox2.removeAllItems();
        jComboBox3.removeAllItems();
        ProyectoA2026.patient.forEach((u) -> {
            jComboBox1.addItem(u.getNombre());
        });
        ProyectoA2026.usuarios.forEach((u) -> {
            if (u.getRol().equalsIgnoreCase("doctor")) {
                jComboBox2.addItem(u.getNombreCompleto());
                jComboBox3.addItem(u.getConsultorio());
            }
        });

        SpinnerHora();
    }

    public void llenarTabla() {
        String[] columnas = {"Paciente", "Doctor", "Consultorio", "Fecha", "Hora", "Motivo", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Cita c : ProyectoA2026.cita) {
            Object[] fila = {c.getPaciente(), c.getDoctor(), c.getConsultorio(), c.getFecha(), c.getHora(), c.getMotivo(), c.getPasoONo()};
            modelo.addRow(fila);
        }
        jTable1.setModel(modelo);
    }

    public void SpinnerHora() {
        Calendar c = Calendar.getInstance();
        Date now = c.getTime();
        SpinnerDateModel modeloS = new SpinnerDateModel(now, null, null, Calendar.MINUTE);
        jSpinner1.setModel(modeloS);
        JSpinner.DateEditor h = new JSpinner.DateEditor(jSpinner1, "HH:mm");
        jSpinner1.setEditor(h);
    }

    public void guardarArchivo() {
        JSONArray listCitas = new JSONArray();
        for (Cita c : ProyectoA2026.cita) {
            JSONObject consulta = new JSONObject();
            consulta.put("paciente", c.getPaciente());
            consulta.put("doctor", c.getDoctor());
            consulta.put("consultorio", c.getConsultorio());
            consulta.put("motivo", c.getMotivo());
            consulta.put("fecha", c.getFecha());
            consulta.put("hora", c.getHora());
            consulta.put("estado", c.getPasoONo());

            listCitas.add(consulta);
        }
        try (FileWriter file = new FileWriter("citas.json")) {
            file.write(listCitas.toJSONString());
            file.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void leerArchivo() {
        JSONParser jSONParser = new JSONParser();

        try (FileReader reader = new FileReader("citas.json")) {
            JSONArray listaCita = (JSONArray) jSONParser.parse(reader);

            for (Object consulta : listaCita) {
                JSONObject citaJSON = (JSONObject) consulta;
                String paciente = (String) citaJSON.get("paciente");
                String doctor = (String) citaJSON.get("doctor");
                String consultorio = (String) citaJSON.get("consultorio");
                String motivo = (String) citaJSON.get("motivo");
                String fecha = (String) citaJSON.get("fecha");
                String hora = (String) citaJSON.get("hora");
                String pasoONo = (String) citaJSON.get("estado");
                if (pasoONo.equals("Pendiente")) {
                    ProyectoA2026.citaPendiente.add(new Cita(paciente, doctor, consultorio, motivo, fecha, hora, pasoONo));
                } else {
                    ProyectoA2026.citaAtendida.add(new Cita(paciente, doctor, consultorio, motivo, fecha, hora, pasoONo));
                }
                ProyectoA2026.cita.add(new Cita(paciente, doctor, consultorio, motivo, fecha, hora, pasoONo));
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public static void guardarObjetoCita(String ruta, Object o) {
        try {
            FileOutputStream fos = new FileOutputStream(ruta);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(o);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   public static Object leerObjetocita(String ruta) {
        try {
            FileInputStream fis = new FileInputStream(ruta);
            ObjectInputStream ois = new ObjectInputStream(fis);
            return ois.readObject();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException ex) {
            System.getLogger(Cusuarios.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

        public static void archivoLeidoCita() {
            ProyectoA2026.cita = (ArrayList<Cita>) leerObjetocita("binarioCita.obj");

            ProyectoA2026.cita.forEach(citaBinario -> {
                citaBinario.getPaciente();
                citaBinario.getDoctor();
                citaBinario.getConsultorio();
                citaBinario.getMotivo();
                citaBinario.getFecha();
                citaBinario.getHora();
                citaBinario.getPasoONo();

                if (citaBinario.getPasoONo().equals("Pendiente")){
                    ProyectoA2026.citaPendiente.add(citaBinario);
                }

                if (citaBinario.getPasoONo().equals("Atendida")){
                    ProyectoA2026.citaAtendida.add(citaBinario);
                }
            });
        }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jSpinner1 = new javax.swing.JSpinner();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jComboBox3 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setText("Regresar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jLabel1.setText("Paciente");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel2.setText("Doctor");

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel4.setText("Motivo de consulta");

        jButton2.setText("Guardar");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jLabel3.setText("Fecha");

        jLabel5.setText("Hora");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton3.setText("Editar");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Eliminar");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jSpinner1.setModel(new javax.swing.SpinnerDateModel(new java.util.Date(1778133600000L), null, null, java.util.Calendar.MINUTE));

        jButton5.setText("Guardar archivo");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jButton6.setText("Cargar archivo");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setText("Consultorio");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(2, 682, Short.MAX_VALUE)
                        .addComponent(jButton1)
                        .addGap(33, 33, 33))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)
                            .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton2)
                                .addGap(18, 18, 18)
                                .addComponent(jButton4))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton6))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(44, 44, 44)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton3)
                            .addComponent(jButton2)
                            .addComponent(jButton4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton5)
                            .addComponent(jButton6)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 34, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(31, 31, 31))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:

        if (cMedica != null) {
            cMedica.setPaciente(jComboBox1.getSelectedItem().toString());
            cMedica.setDoctor(jComboBox2.getSelectedItem().toString());
            cMedica.setMotivo(jTextField1.getText());
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            String fFecha = formato.format(jDateChooser1.getDate());
            cMedica.setFecha(fFecha);
            SimpleDateFormat formatoH = new SimpleDateFormat("HH:mm");
            Date HrSelect = (Date) jSpinner1.getValue();
            cMedica.setHora(formatoH.format(HrSelect));
            cMedica.setConsultorio(jComboBox3.getSelectedItem().toString());

            cMedica.setPasoONo("Pendiente");

            JOptionPane.showMessageDialog(this, "Cita modificada");
            jTextField1.setText("");
            jDateChooser1.setDate(null);
            llenarTabla();

        } else {
            Cita nuevo = new Cita();
            nuevo.setPaciente(jComboBox1.getSelectedItem().toString());
            nuevo.setMotivo(jTextField1.getText());
            nuevo.setDoctor(jComboBox2.getSelectedItem().toString());

            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            String fFecha = formato.format(jDateChooser1.getDate());
            nuevo.setFecha(fFecha);
            SimpleDateFormat formatoH = new SimpleDateFormat("HH:mm");
            Date HrSelect = (Date) jSpinner1.getValue();
            nuevo.setHora(formatoH.format(HrSelect));
            nuevo.setConsultorio(jComboBox3.getSelectedItem().toString());

            nuevo.setPasoONo("Pendiente");

            ProyectoA2026.cita.add(nuevo);
            if (nuevo.getPasoONo().equals("Pendiente")) {
                ProyectoA2026.citaPendiente.add(nuevo);
            } else {
                ProyectoA2026.citaAtendida.add(nuevo);
            }
            JOptionPane.showMessageDialog(this, "Cita agregada");
            jTextField1.setText("");
            jDateChooser1.setDate(null);
            llenarTabla();
            
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        int i = jTable1.getSelectedRow();

        if (i >= 0) {
            ProyectoA2026.cita.remove(i);
            JOptionPane.showMessageDialog(this, "Cita eliminada.");
            llenarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione una cita.");
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        int i = jTable1.getSelectedRow();
        if (i >= 0) {
            try {
                cMedica = ProyectoA2026.cita.get(i);
                jTextField1.setText(cMedica.getMotivo());
                jComboBox1.setSelectedItem(cMedica.getPaciente());
                jComboBox2.setSelectedItem(cMedica.getDoctor());
                jComboBox3.setSelectedItem(cMedica.getConsultorio());
                String date = cMedica.getFecha().trim();
                SimpleDateFormat form = new SimpleDateFormat("dd/MM/yyyy");
                Date sF;
                sF = form.parse(date);
                jDateChooser1.setDate(sF);
                String hrs = cMedica.getHora().trim();
                SimpleDateFormat formHr = new SimpleDateFormat("HH:mm");
                Date h = formHr.parse(hrs);
                jSpinner1.setValue(h);
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un consultorio.");
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        guardarArchivo();
        JOptionPane.showMessageDialog(this, "Archivo creado");
        guardarObjetoCita("binarioCita.obj", ProyectoA2026.cita);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        leerArchivo();
        llenarTabla();
    }//GEN-LAST:event_jButton6ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JComboBox<String> jComboBox3;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
