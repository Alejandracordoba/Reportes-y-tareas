/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

public class Tarea {
    private LocalDate fecha;
    private String area;
    private String estado;
    private boolean remoto;
    private String descripcion;
    private String base;

    public Tarea(LocalDate fecha, String area,String base, String estado, boolean remoto, String descripcion) {
        this.fecha = fecha;
        this.area = area;
        this.base = base;
        this.estado = estado;
        this.remoto = remoto;
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() { return fecha; }
    public String getArea() { return area; }
    public String getBase() { return base; }
    public String getEstado() { return estado; }
    public boolean isRemoto() { return remoto; }
    public String getDescripcion() { return descripcion; }
    
}