package com.example;

public class CuentaBancaria {

    // Atributos privados
    private String titular;
    private double saldo;

    // Constructor parametrizado
    public CuentaBancaria(String titular, double saldoInicial) {
        this.titular = titular;

        if (saldoInicial < 0) {
            this.saldo = 0;
        } else {
            this.saldo = saldoInicial;
        }
    }

    // Getters y Setter
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // SOLO GETTER (no hay setter de saldo)
    public double getSaldo() {
        return saldo;
    }

    //METODOS
    // Método depositar
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
        } else {
            System.out.println("La cantidad a depositar debe ser mayor que 0.");
        }
    }

    // Método retirar
    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a retirar debe ser mayor que 0.");
        } else if (saldo < cantidad) {
            System.out.println("Fondos insuficientes.");
        } else {
            saldo -= cantidad;
        }
    }

    // toString
    public String toString() {
        return "CuentaBancaria [titular=" + titular + ", saldo=" + saldo + "]";
    }
}