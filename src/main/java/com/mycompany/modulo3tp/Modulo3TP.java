/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.modulo3tp;

/**
 *
 * @author mauri_bcda
 */
public class Modulo3TP {

    public static void main(String[] args) {

        // Descomentar para probar con cada punto la clase/s requeridas
        // 1) 
        // instancio objeto Estudiante
        //Estudiante estudiante1 = new Estudiante("Mauricio", "Rios", "Programacion II", 7.5);
        //estudiante1.mostrarInfo();
        //estudiante1.subirCalificacion(1.0);
        //estudiante1.bajarCalificacion(0.5);
        //estudiante1.mostrarInfo();
        // 2)
        //instancio objeto Mascota
        //Mascota mascota1 = new Mascota("Firulais", "Perro", 3);
        //mascota1.mostrarInfo();
        //mascota1.cumplirAnios();
        //mascota1.mostrarInfo();
        // 3)
        //Libro libro1 = new Libro("El Quijote", "Cervantes", 1605);
        ///libro1.mostrarInfo();
        //libro1.setAñoPublicacion(-200);  // invalido
        //libro1.setAñoPublicacion(2020);  // valido
        //libro1.mostrarInfo();
        
        // 4)
        //Gallina gallina1 = new Gallina(1, 2);
        //Gallina gallina2 = new Gallina(2, 1);

        //gallina1.envejecer();
        //gallina1.ponerHuevo();
        //gallina1.ponerHuevo();

        //gallina2.envejecer();
        //gallina2.ponerHuevo();

        //gallina1.mostrarEstado();
        //gallina2.mostrarEstado();
        
        // 5)
        NaveEspacial nave = new NaveEspacial("Apollo", 50);

        nave.mostrarEstado();

        // Intentar avanzar sin recargar
        nave.avanzar(200);

        // Despegar
        nave.despegar();

        // Recargar combustible
        nave.recargarCombustible(40);

        // Avanzar correctamente
        nave.avanzar(60);

        nave.mostrarEstado();
    }

    static class Estudiante {

        String nombre;
        String apellido;
        String curso;
        double calificacion;

        public Estudiante(String nombre, String apellido, String curso, double calificacion) {
            this.nombre = nombre;
            this.apellido = apellido;
            this.curso = curso;
            this.calificacion = calificacion;
        }

        public void mostrarInfo() {
            System.out.println("Estudiante: " + nombre + " " + apellido);
            System.out.println("Curso: " + curso);
            System.out.println("Calificacion: " + calificacion);
        }

        public void subirCalificacion(double puntos) {
            calificacion += puntos;
        }

        public void bajarCalificacion(double puntos) {
            calificacion -= puntos;
        }
    }

    static class Mascota {

        String nombre;
        String especie;
        int edad;

        public Mascota(String nombre, String especie, int edad) {
            this.nombre = nombre;
            this.especie = especie;
            this.edad = edad;
        }

        public void mostrarInfo() {
            System.out.println("Mascota: " + nombre + " | Especie: " + especie + " | Edad: " + edad + " anios");
        }

        public void cumplirAnios() {
            edad++;
        }
    }

    static class Libro {

        private String titulo;
        private String autor;
        private int añoPublicacion;

        public Libro(String titulo, String autor, int añoPublicacion) {
            this.titulo = titulo;
            this.autor = autor;
            setAñoPublicacion(añoPublicacion);
        }

        public String getTitulo() {
            return titulo;
        }

        public String getAutor() {
            return autor;
        }

        public int getAñoPublicacion() {
            return añoPublicacion;
        }

        public void setAñoPublicacion(int año) {
            if (año > 0 && año <= 2025) {
                this.añoPublicacion = año;
            } else {
                System.out.println("Anio invalido: " + año);
            }
        }

        public void mostrarInfo() {
            System.out.println("Libro: " + titulo + " | Autor: " + autor + " | Anio: " + añoPublicacion);
        }
    }

    static class Gallina {

        int idGallina;
        int edad;
        int huevosPuestos;

        public Gallina(int idGallina, int edad) {
            this.idGallina = idGallina;
            this.edad = edad;
            this.huevosPuestos = 0;
        }

        public void ponerHuevo() {
            huevosPuestos++;
        }

        public void envejecer() {
            edad++;
        }

        public void mostrarEstado() {
            System.out.println("Gallina #" + idGallina + " | Edad: " + edad + " anios | Huevos: " + huevosPuestos);
        }
    }

    static class NaveEspacial {

        private String nombre;
        private int combustible;
        private final int CAPACIDAD_MAX = 100; //Se agrega atributo para controlar el combustible 100% cap max

        public NaveEspacial(String nombre, int combustibleInicial) {
            this.nombre = nombre;
            if (combustibleInicial > CAPACIDAD_MAX) {
                this.combustible = CAPACIDAD_MAX;
            } else {
                this.combustible = combustibleInicial;
            }
        }

        public void despegar() {
            if (combustible >= 10) {
                combustible -= 10;
                System.out.println(nombre + " ha despegado.");
            } else {
                System.out.println("No hay suficiente combustible para despegar.");
            }
        }

        public void avanzar(int distancia) {
            int consumo = distancia / 2;
            if (combustible >= consumo) {
                combustible -= consumo;
                System.out.println(nombre + " avanzo " + distancia + " km. Combustible consumido: " + consumo);
            } else {
                System.out.println("Combustible insuficiente para avanzar " + distancia + " km.");
            }
        }

        public void recargarCombustible(int cantidad) {
            if (cantidad > 0) {
                if (combustible + cantidad > CAPACIDAD_MAX) {
                    combustible = CAPACIDAD_MAX;
                    System.out.println("Combustible recargado al maximo.");
                } else {
                    combustible += cantidad;
                    System.out.println("Combustible recargado en " + cantidad + " unidades.");
                }
            } else {
                System.out.println("La cantidad de recarga debe ser positiva.");
            }
        }

        public void mostrarEstado() {
            System.out.println("Nave: " + nombre + " | Combustible: " + combustible + "/" + CAPACIDAD_MAX);
        }
    }
}
