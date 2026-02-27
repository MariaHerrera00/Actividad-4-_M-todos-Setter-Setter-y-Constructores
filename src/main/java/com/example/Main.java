package com.example;

public class Main {
    public static void main(String[] args) {
        //Libro
        System.out.println("Ejercicio 1: Constructores y sobrecarga\n");

        System.out.println("1");
        Libro libro1 = new Libro();
        libro1.mostrarDetalles();

        System.out.println("\n2");
        Libro libro2 = new Libro("El Quijote", "Miguel de Cervantes");
        libro2.mostrarDetalles();

        System.out.println("\n3");
        Libro libro3 = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 417);
        libro3.mostrarDetalles();

        //CuentaBancaria
        System.out.println("\nEjercicio 2: Encapsulamiento\n");
        CuentaBancaria cuenta = new CuentaBancaria("Maria", 500);

        cuenta.depositar(200);
        System.out.println("Saldo despúes de depositar 200 = " + cuenta.getSaldo()); // Debería ser 700

        System.out.println("\nDetalles de la cuenta: " + cuenta); // Debería mostrar titular y saldo

        System.out.println("\nIntentando retirar 1000...");
        cuenta.retirar(1000); // Debería mostrar error

        //Estudiante
        System.out.println("\nEjercicio 3: Logica y metodos\n");
        Estudiante estudiante = new Estudiante("Juan", 20, 2.5);
        estudiante.mostrarInfo();
    }
}
    