/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.proyectoa2026;

import java.util.ArrayList;

/**
 *
 * @author hugoarchila
 */
public class ProyectoA2026 {
    
    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static Usuario usuarioLogin;
    
    public static ArrayList<conMedicos> consult = new ArrayList<>();
    public static conMedicos personaAsign;
    
    public static ArrayList<Paciente> patient = new ArrayList<>();
    public static Paciente sick;
    
    public static ArrayList<Cita> cita = new ArrayList<>();
    
    public static ArrayList<Cita> citaPendiente = new ArrayList<>();
    
    public static ArrayList<Cita> citaAtendida = new ArrayList<>();
    
    public static ArrayList<enfe> enfermera = new ArrayList<>();
    
    public static ArrayList<TelefonoRamdon> telefonos = new ArrayList<>();
    
    public static void main(String[] args) {
        Usuario u = new Usuario();
        u.setNombreCompleto("Luis Perez");
        u.setNombre("admin");
        u.setPassword("admin");
        u.setRol("administrador");
        usuarios.add(u);
        Login l = new Login();
        l.setVisible(true);
        
        Cusuarios.archivoLeido();
        
        cPaciente.archivoLeidoPaciente();
        
        CitaMedicaSecretaria.archivoLeidoCita();
    }
}
