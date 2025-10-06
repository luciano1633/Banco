package com.duoc.banco_xyz.model;

public class Interes {
    private long cuentaId;
    private String nombre;
    private Double saldo;
    private Integer edad;
    private String tipo;

    public Interes() {}

    public Interes(long cuentaId, String nombre, Double saldo, Integer edad, String tipo) {
        this.cuentaId = cuentaId;
        this.nombre = nombre;
        this.saldo = saldo;
        this.edad = edad;
        this.tipo = tipo;
    }

    public long getCuentaId() { return cuentaId; }
    public void setCuentaId(long cuentaId) { this.cuentaId = cuentaId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getSaldo() { return saldo; }
    public void setSaldo(Double saldo) { this.saldo = saldo; }
    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}