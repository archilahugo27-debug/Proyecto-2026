/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectoa2026;

import static com.mycompany.proyectoa2026.ProyectoA2026.patient;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author hugoarchila
 */
public class cPaciente extends javax.swing.JFrame {

    public Paciente modificarPaciente;

    /**
     * Creates new form cPaciente
     */
    public cPaciente() {
        initComponents();
        llenarTabla();
    }

    public void llenarTabla() {
        String[] columnas = {"Nombre", "Edad", "Peso", "Estatura", "telefono"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Paciente p : ProyectoA2026.patient) {
            Object[] fila = {p.getNombre(), p.getEdad(), p.getPeso(), p.getEstatura(), p.getPhone()};
            modelo.addRow(fila);
        }
        jTable1.setModel(modelo);
    }

    public void guardarArchivo(String nomArchivo, ArrayList<Paciente> patient) throws TransformerConfigurationException, TransformerException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            DOMImplementation implementation = builder.getDOMImplementation();
            Document document = (Document) implementation.createDocument(null, nomArchivo, null);
            document.setXmlVersion("1.0");

            Element raiz = document.getDocumentElement();

            for (Paciente p : patient) {
                Element itemNode = document.createElement("PACIENTE");

                Element nombreNode = document.createElement("NOMBRE");
                nombreNode.appendChild(document.createTextNode(p.getNombre()));

                Element edadNode = document.createElement("EDAD");
                edadNode.appendChild(document.createTextNode("" + p.getEdad()));

                Element pesoNode = document.createElement("PESO");
                pesoNode.appendChild(document.createTextNode("" + p.getPeso()));

                Element estaturaNode = document.createElement("ESTATURA");
                estaturaNode.appendChild(document.createTextNode("" + p.getEstatura()));

                Element telefonosNode = document.createElement("TELEFONOS");
                for (String tel : p.getPhone()) {
                    Element telefonoNode = document.createElement("TELEFONO");
                    telefonoNode.appendChild(document.createTextNode(tel));
                    telefonosNode.appendChild(telefonoNode);
                }

                itemNode.appendChild(nombreNode);
                itemNode.appendChild(edadNode);
                itemNode.appendChild(pesoNode);
                itemNode.appendChild(estaturaNode);
                itemNode.appendChild(telefonosNode);

                raiz.appendChild(itemNode);
            }

            Source source = new DOMSource(document);
            Result result = new StreamResult(new java.io.File(nomArchivo + ".xml"));
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.transform(source, result);

        } catch (ParserConfigurationException e) {
            Logger.getLogger(cPaciente.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    public void leerArchivo() {
        try {
            File archivo = new File("Pacientes.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = factory.newDocumentBuilder();
            Document document = documentBuilder.parse(archivo);

            document.getDocumentElement().normalize();

            NodeList patient = document.getElementsByTagName("PACIENTE");

            for (int i = 0; i < patient.getLength(); i++) {
                Node nodo = patient.item(i);
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) nodo;
                    Paciente p = new Paciente();
                    p.setNombre(element.getElementsByTagName("NOMBRE").item(0).getTextContent());
                    p.setEdad(Integer.parseInt(element.getElementsByTagName("EDAD").item(0).getTextContent()));
                    p.setPeso(Double.parseDouble(element.getElementsByTagName("PESO").item(0).getTextContent()));
                    p.setEstatura(Double.parseDouble(element.getElementsByTagName("ESTATURA").item(0).getTextContent()));

                    NodeList telefonos = element.getElementsByTagName("TELEFONOS");
                    if (telefonos.getLength() > 0) {
                        Element telefonosElement = (Element) telefonos.item(0);
                        NodeList telList = telefonosElement.getElementsByTagName("TELEFONO");
                        for (int j = 0; j < telList.getLength(); j++) {
                            p.getPhone().add(telList.item(j).getTextContent());
                        }
                    }
                    yExiste(p);
                    llenarTabla();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void yExiste(Paciente p) {
        boolean existe = true;
        for (Paciente s : ProyectoA2026.patient) {
            if (s.getNombre().equals(p.getNombre())) {
                existe = false;
                break;
            }
        }

        if (existe) {
            ProyectoA2026.patient.add(p);
        }
    }

    public static void guardarObjetoPaciente(String ruta, Object o) {
        try {
            FileOutputStream fos = new FileOutputStream(ruta);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(o);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Object leerObjetoPaciente(String ruta) {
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

    public static void archivoLeidoPaciente() {
        ProyectoA2026.patient = (ArrayList<Paciente>) leerObjetoPaciente("binarioPaciente.obj");
        ProyectoA2026.patient.forEach(pacienteBinario -> {
            pacienteBinario.getNombre();
            pacienteBinario.getEdad();
            pacienteBinario.getPeso();
            pacienteBinario.getEstatura();
            pacienteBinario.getPhone();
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        jLabel1.setText("Nombre");

        jLabel2.setText("Edad");

        jLabel3.setText("Peso");

        jLabel4.setText("Estatura");

        jLabel5.setText("Telefono");

        jButton1.setText("Guardar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Editar");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Eliminar");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Regreasar");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jButton5.setText("Guardar archivo");
        jButton5.addActionListener(this::jButton5ActionPerformed);

        jButton6.setText("Leer Archivo");
        jButton6.addActionListener(this::jButton6ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 95, Short.MAX_VALUE)
                                    .addComponent(jTextField2)
                                    .addComponent(jTextField3)
                                    .addComponent(jTextField4)
                                    .addComponent(jTextField5))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(127, 127, 127)
                                .addComponent(jButton4)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton5)
                                .addGap(18, 18, 18)
                                .addComponent(jButton6))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(18, 18, 18)
                                .addComponent(jButton3)
                                .addGap(18, 18, 18)
                                .addComponent(jButton2)))
                        .addGap(0, 46, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton3)
                    .addComponent(jButton2))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton5)
                    .addComponent(jButton6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(jButton4)
                .addGap(28, 28, 28))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        int i = jTable1.getSelectedRow();

        if (i >= 0) {
            modificarPaciente = ProyectoA2026.patient.get(i);
            jTextField1.setText(modificarPaciente.getNombre());
            jTextField2.setText(String.valueOf(modificarPaciente.getEdad()));
            jTextField3.setText(String.valueOf(modificarPaciente.getPeso()));
            jTextField4.setText(String.valueOf(modificarPaciente.getEstatura()));
            jTextField5.setText(String.join(",", modificarPaciente.getPhone()));
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente.");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        int i = jTable1.getSelectedRow();
        if (i >= 0) {
            ProyectoA2026.patient.remove(i);
            JOptionPane.showMessageDialog(this, "Paciente eliminado.");
            llenarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un paciente.");
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (modificarPaciente != null) {
            modificarPaciente.setNombre(jTextField1.getText());
            modificarPaciente.setEdad(Integer.parseInt(jTextField2.getText()));
            modificarPaciente.setPeso(Double.parseDouble(jTextField3.getText()));
            modificarPaciente.setEstatura(Double.parseDouble(jTextField4.getText()));
            modificarPaciente.getPhone().add(jTextField5.getText());
            llenarTabla();
            modificarPaciente = null;
            jTextField1.setText("");
            jTextField2.setText("");
            jTextField3.setText("");
            jTextField4.setText("");
            jTextField5.setText("");
            JOptionPane.showMessageDialog(this, "Paciente modificado exitosamente");
        } else {
            Paciente nuevo = new Paciente();
            nuevo.setNombre(jTextField1.getText());
            nuevo.setEdad(Integer.parseInt(jTextField2.getText()));
            nuevo.setPeso(Double.parseDouble(jTextField3.getText()));
            nuevo.setEstatura(Double.parseDouble(jTextField4.getText()));
            nuevo.getPhone().add(jTextField5.getText());
            ProyectoA2026.patient.add(nuevo);
            JOptionPane.showMessageDialog(this, "Paciente agregado exitosamente");
            llenarTabla();
            jTextField1.setText("");
            jTextField2.setText("");
            jTextField3.setText("");
            jTextField4.setText("");
            jTextField5.setText("");
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        String nomArchivo = "Pacientes";
        try {
            guardarArchivo(nomArchivo, patient);
        } catch (Exception e) {
            e.printStackTrace();
        }
        JOptionPane.showMessageDialog(this, "Archivo creado");
        
        guardarObjetoPaciente("binarioPaciente.obj", ProyectoA2026.patient);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        try {
            leerArchivo();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton6ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables
}
