package com.mycompany.proyectoa2026;

import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author hugoarchila
 */
public class recetaMedica {

    public String descripcionDosis;
    public ArrayList<String> medicamentos = new ArrayList<>();

    @Override
    public String toString() {
        return "Dosis: " + descripcionDosis + ", Medicamentos: " + String.join(", ", medicamentos);
    }
}
