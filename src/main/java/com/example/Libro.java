package com.example;


//Atributos
public class Libro {
    private String titulo;
    private String autor;
    private int paginas;

//Constructor vacio
    public Libro() {
        titulo = "Desconocido";
        autor = "Anonimo";
        paginas = 0;
    }

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        paginas = 0;
    }

    public Libro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

//Metodo
    public void mostrarDetalles() {
    System.out.println("Titulo: " + titulo);
    System.out.println("Autor: " + autor);
    System.out.println("Paginas: " + paginas);
    }




}
