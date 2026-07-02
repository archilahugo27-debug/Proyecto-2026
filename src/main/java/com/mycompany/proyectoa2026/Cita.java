/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectoa2026;

import java.io.Serializable;

/**
 *
 * @author hugoarchila
 */
public class Cita implements Serializable {

    private String paciente;
    private String doctor;
    private String consultorio;
    private String motivo;
    private String fecha;
    private String Hora;
    private String pasoONo;
    private recetaMedica receta;

    public Cita(String paciente, String doctor, String consultorio, String motivo, String fecha, String Hora, String pasoONo) {
        this.paciente = paciente;
        this.doctor = doctor;
        this.consultorio = consultorio;
        this.motivo = motivo;
        this.fecha = fecha;
        this.Hora = Hora;
        this.pasoONo = pasoONo;
    }

    /**
     * @return the receta
     */
    public recetaMedica getReceta() {
        return receta;
    }

    /**
     * @param receta the receta to set
     */
    public void setReceta(recetaMedica receta) {
        this.receta = receta;
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return Hora;
    }

    public void setHora(String Hora) {
        this.Hora = Hora;
    }

    public String getPasoONo() {
        return pasoONo;
    }

    public void setPasoONo(String pasoONo) {
        this.pasoONo = pasoONo;
    }

    Cita() {
    }
}
