package com.duoc.banco_xyz.service;

import com.duoc.banco_xyz.model.Cuenta;
import com.duoc.banco_xyz.model.CuentaAnual;
import com.duoc.banco_xyz.model.Transaccion;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;


import com.duoc.banco_xyz.model.Interes;
@Service

public class DataService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private List<Transaccion> transacciones = new ArrayList<>();
    private List<CuentaAnual> cuentasAnuales = new ArrayList<>();
    private List<Cuenta> cuentas = new ArrayList<>();
    private List<Interes> intereses = new ArrayList<>();

    // Contadores para logging
    private int validTransacciones = 0;
    private int invalidTransacciones = 0;
    private int validCuentasAnuales = 0;
    private int invalidCuentasAnuales = 0;
    private int validCuentas = 0;
    private int invalidCuentas = 0;
    private int validIntereses = 0;
    private int invalidIntereses = 0;

    @PostConstruct
    public void loadData() {
        createTables();
        loadTransacciones();
        loadCuentasAnuales();
        loadCuentas();
        loadIntereses();
        System.out.println("=== Resumen de Carga de Datos ===");
        System.out.println("Total Válidos: " + (validTransacciones + validCuentasAnuales + validCuentas + validIntereses));
        System.out.println("Total Inválidos: " + (invalidTransacciones + invalidCuentasAnuales + invalidCuentas + invalidIntereses));
    }

    private void loadIntereses() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("data/intereses.csv")))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 5) {
                    try {
                        long cuentaId = Long.parseLong(parts[0]);
                        String nombre = parts[1];
                        Double saldo = null;
                        if (!parts[2].isEmpty()) saldo = Double.parseDouble(parts[2]);
                        Integer edad = null;
                        if (!parts[3].isEmpty()) edad = Integer.parseInt(parts[3]);
                        String tipo = parts[4];
                        intereses.add(new Interes(cuentaId, nombre, saldo, edad, tipo));
                        validIntereses++;
                    } catch (Exception e) {
                        invalidIntereses++;
                    }
                } else {
                    invalidIntereses++;
                }
            }
            System.out.println("Intereses: Válidos=" + validIntereses + ", Inválidos=" + invalidIntereses);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Interes> getIntereses() {
        return intereses;
    }

    private void createTables() {
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS transacciones (id BIGINT PRIMARY KEY, fecha VARCHAR(255), monto DOUBLE, tipo VARCHAR(255))");
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS cuentas_anuales (cuenta_id BIGINT, fecha VARCHAR(255), transaccion VARCHAR(255), monto DOUBLE, descripcion VARCHAR(255))");
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS cuentas (cuenta_id BIGINT PRIMARY KEY, nombre VARCHAR(255), saldo DOUBLE, edad INT, tipo VARCHAR(255))");
    }

    private void loadTransacciones() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("data/transacciones.csv")))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 4 && isValidTransaccion(parts[1], parts[2], parts[3])) {
                    long id = Long.parseLong(parts[0]);
                    String fecha = parts[1];
                    double monto = Double.parseDouble(parts[2]);
                    String tipo = parts[3];
                    transacciones.add(new Transaccion(id, fecha, monto, tipo));
                    jdbcTemplate.update("INSERT INTO transacciones (id, fecha, monto, tipo) VALUES (?, ?, ?, ?)", id, fecha, monto, tipo);
                    validTransacciones++;
                } else {
                    invalidTransacciones++;
                }
            }
            System.out.println("Transacciones: Válidas=" + validTransacciones + ", Inválidas=" + invalidTransacciones);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadCuentasAnuales() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("data/cuentas_anuales.csv")))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 5 && isValidCuentaAnual(parts[1], parts[3])) {
                    long cuentaId = Long.parseLong(parts[0]);
                    String fecha = parts[1];
                    String transaccion = parts[2];
                    double monto = Double.parseDouble(parts[3]);
                    String descripcion = parts[4];
                    cuentasAnuales.add(new CuentaAnual(cuentaId, fecha, transaccion, monto, descripcion));
                    jdbcTemplate.update("INSERT INTO cuentas_anuales (cuenta_id, fecha, transaccion, monto, descripcion) VALUES (?, ?, ?, ?, ?)", cuentaId, fecha, transaccion, monto, descripcion);
                    validCuentasAnuales++;
                } else {
                    invalidCuentasAnuales++;
                }
            }
            System.out.println("Cuentas Anuales: Válidas=" + validCuentasAnuales + ", Inválidas=" + invalidCuentasAnuales);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadCuentas() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                getClass().getClassLoader().getResourceAsStream("data/intereses.csv")))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 5 && isValidCuenta(parts[2], parts[3], parts[4])) {
                    long cuentaId = Long.parseLong(parts[0]);
                    String nombre = parts[1];
                    double saldo = Double.parseDouble(parts[2]);
                    int edad = Integer.parseInt(parts[3]);
                    String tipo = parts[4];
                    cuentas.add(new Cuenta(cuentaId, nombre, saldo, edad, tipo));
                    jdbcTemplate.update("INSERT INTO cuentas (cuenta_id, nombre, saldo, edad, tipo) VALUES (?, ?, ?, ?, ?)", cuentaId, nombre, saldo, edad, tipo);
                    validCuentas++;
                } else {
                    invalidCuentas++;
                }
            }
            System.out.println("Cuentas: Válidas=" + validCuentas + ", Inválidas=" + invalidCuentas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Transaccion> getTransacciones() {
        return transacciones;
    }

    public List<CuentaAnual> getCuentasAnuales() {
        return cuentasAnuales;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    // Business logic: calculate balance for a cuentaId
    public double getSaldo(long cuentaId) {
        double saldo = 0;
        for (CuentaAnual ca : cuentasAnuales) {
            if (ca.getCuentaId() == cuentaId) {
                if ("deposito".equals(ca.getTransaccion()) || "ingreso".equals(ca.getTransaccion())) {
                    saldo += ca.getMonto();
                } else if ("retiro".equals(ca.getTransaccion()) || "compra".equals(ca.getTransaccion())) {
                    saldo -= Math.abs(ca.getMonto());
                }
            }
        }
        return saldo;
    }

    private boolean isValidTransaccion(String fecha, String montoStr, String tipo) {
        if (fecha.isEmpty() || montoStr.isEmpty() || tipo.isEmpty()) return false;
        // Validar fecha YYYY-MM-DD
        if (!isValidDate(fecha, "yyyy-MM-dd")) return false;
        // Validar monto positivo
        try {
            double monto = Double.parseDouble(montoStr);
            if (monto <= 0) return false;
        } catch (NumberFormatException e) {
            return false;
        }
        // Validar tipo
        return "credito".equals(tipo) || "debito".equals(tipo);
    }

    private boolean isValidCuentaAnual(String fecha, String montoStr) {
        if (fecha.isEmpty() || montoStr.isEmpty()) return false;
        // Validar fecha DD-MM-YYYY
        if (!isValidDate(fecha, "dd-MM-yyyy")) return false;
        // Validar monto mayor a 0
        try {
            double monto = Double.parseDouble(montoStr);
            return monto > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidCuenta(String saldoStr, String edadStr, String tipo) {
        if (saldoStr.isEmpty() || edadStr.isEmpty() || tipo.isEmpty()) return false;
        // Validar saldo >= 0
        try {
            double saldo = Double.parseDouble(saldoStr);
            if (saldo < 0) return false;
        } catch (NumberFormatException e) {
            return false;
        }
        // Validar edad 1-120
        try {
            int edad = Integer.parseInt(edadStr);
            if (edad < 1 || edad > 120) return false;
        } catch (NumberFormatException e) {
            return false;
        }
        // Validar tipo
        return !"unknown".equals(tipo) && !"-1".equals(tipo);
    }

    private boolean isValidDate(String dateStr, String pattern) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
            LocalDate.parse(dateStr, formatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
