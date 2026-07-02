/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.proyectoa2026;

import static com.mycompany.proyectoa2026.ProyectoA2026.telefonos;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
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
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *
 * @author hugoarchila
 */
public class TelefonoAdmin extends javax.swing.JFrame {

    /**
     * Creates new form TelefonoAdmin
     */
    public TelefonoAdmin() {
        initComponents();
        llenarTabla();
    }

    public void llenarTabla() {
        String[] columnas = {"Codigo", "Telefono", "Tipo", "Direccion"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        ProyectoA2026.telefonos.forEach((u) -> {
            Object[] fila = {u.getCodigo(), u.getNumeroTelefono(), u.getTipo(), u.getDireccion()};
            modelo.addRow(fila);
        });

        jTable1.setModel(modelo);
    }

    public void leerArchivoCsv(String ruta) {
        try {
            File f = new File(ruta);
            FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr);

            String linea = br.readLine();

            while (linea != null) {
                String[] datos = linea.split("\\|");
                if (datos.length == 4) {
                    TelefonoRamdon u = new TelefonoRamdon();
                    u.setCodigo(datos[0]);
                    u.setNumeroTelefono(datos[1]);
                    u.setTipo(datos[2]);
                    u.setDireccion(datos[3]);
                    ProyectoA2026.telefonos.add(u);
                }
                linea = br.readLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void leerArchivoJson() {
        JSONParser jSONParser = new JSONParser();

        try (FileReader reader = new FileReader("Telefono.json")) {
            JSONArray listaTelefono = (JSONArray) jSONParser.parse(reader);

            for (Object tel : listaTelefono) {
                JSONObject telefonoJSON = (JSONObject) tel;
                String codigo = (String) telefonoJSON.get("codigo");
                String telefono = (String) telefonoJSON.get("telefono");
                String tipo = (String) telefonoJSON.get("tipo");
                String direccion = (String) telefonoJSON.get("direccion");

                telefonos.add(new TelefonoRamdon(codigo, telefono, tipo, direccion));
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void leerArchivoXml() {
        try {
            File archivo = new File("Telefonos.xml.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = factory.newDocumentBuilder();
            Document document = documentBuilder.parse(archivo);

            document.getDocumentElement().normalize();

            NodeList cel = document.getElementsByTagName("Telefonos");

            for (int i = 0; i < cel.getLength(); i++) {
                Node nodo = cel.item(i);
                if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) nodo;
                    TelefonoRamdon p = new TelefonoRamdon();
                    p.setCodigo(element.getElementsByTagName("Codigo").item(0).getTextContent());
                    p.setNumeroTelefono(element.getElementsByTagName("Telefono").item(0).getTextContent());
                    p.setTipo(element.getElementsByTagName("Tipo").item(0).getTextContent());
                    p.setDireccion(element.getElementsByTagName("Direccion").item(0).getTextContent());
                    ProyectoA2026.telefonos.add(p);
                    llenarTabla();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void guardarArchivo(String nomArchivo, ArrayList<TelefonoRamdon> telefono) throws TransformerConfigurationException, TransformerException {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        try {
            DocumentBuilder builder = factory.newDocumentBuilder();
            DOMImplementation implementation = builder.getDOMImplementation();
            Document document = (Document) implementation.createDocument(null, nomArchivo, null);
            document.setXmlVersion("1.0");

            Element raiz = document.getDocumentElement();

            for (TelefonoRamdon p : telefonos) {
                Element itemNode = document.createElement("Telefonos");

                Element nombreNode = document.createElement("Codigo");
                nombreNode.appendChild(document.createTextNode(p.getCodigo()));

                Element edadNode = document.createElement("Telefono");
                edadNode.appendChild(document.createTextNode("" + p.getNumeroTelefono()));

                Element pesoNode = document.createElement("Tipo");
                pesoNode.appendChild(document.createTextNode("" + p.getTipo()));

                Element estaturaNode = document.createElement("Direccion");
                estaturaNode.appendChild(document.createTextNode("" + p.getDireccion()));

                itemNode.appendChild(nombreNode);
                itemNode.appendChild(edadNode);
                itemNode.appendChild(pesoNode);
                itemNode.appendChild(estaturaNode);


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
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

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

        jButton1.setText("Regresar");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setText("Cargar csv");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        jButton3.setText("Cargar xml");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        jButton4.setText("Cargar Json");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1)
                    .addComponent(jButton3)
                    .addComponent(jButton2)
                    .addComponent(jButton4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 151, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 3, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(123, 123, 123)
                .addComponent(jButton2)
                .addGap(18, 18, 18)
                .addComponent(jButton3)
                .addGap(18, 18, 18)
                .addComponent(jButton4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        leerArchivoCsv("Telefono.csv");
        llenarTabla();
        JOptionPane.showMessageDialog(this, "Archivo cargado exitosamente.");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        leerArchivoJson();
        llenarTabla();
        JOptionPane.showMessageDialog(this, "Archivo cargado exitosamente.");
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        try {
            leerArchivoXml();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables
}
