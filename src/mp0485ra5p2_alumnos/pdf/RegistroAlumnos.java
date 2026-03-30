/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mp0485ra5p2_alumnos.pdf;

import java.util.Scanner;
import java.io.*;

/**
 *
 * @author chenj
 */
public class RegistroAlumnos {

    public static int menu() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("----- MENU -----");
        System.out.println("1.- Agregar un nuevo alumno al archivo");
        System.out.println("2.- Mostrar la lista de alumnos registrados");
        System.out.println("3.- Eliminar un alumno del registro");
        System.out.println("4.- Buscar un alumno por su DNI");
        System.out.println("5.- Salir del programa");
        System.out.println("Introduzca una opcion:");
        int opcion = scanner.nextInt();
        scanner.nextLine();
        return opcion;

    }

    public static void agregarUnNuevoAlumnoAlArchivo() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el nombre del alumno:");
        String nombre = scanner.nextLine();

        System.out.println("Ingresa el apellido del alumno:");
        String apellido = scanner.nextLine();

        System.out.println("Ingresa la edad del alumno");
        int edad = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Ingresa el curso del alumno:");
        String curso = scanner.nextLine();

        System.out.println("Ingresa el DNI del alumno:");
        String dni = scanner.nextLine();

        Alumno a = new Alumno(nombre, apellido, edad, curso, dni);

        try {
            FileWriter fw = new FileWriter("registro.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(nombre + "," + apellido + "," + edad + "," + curso + "," + dni);
            bw.newLine();

            bw.flush();
            bw.close();

            System.out.println("El archivo se ha guardado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }

    }

    public static void mostrarLaListaDeAlumnosRegistrados() {

        try {
            FileReader fr = new FileReader("registro.txt");
            BufferedReader br = new BufferedReader(fr);

            String linia;

            System.out.println("Contenido del archivo:");
            System.out.println("------------------------");

            while ((linia = br.readLine()) != null) {
                System.out.println(linia);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("Error al mostrar el archivo: " + e.getMessage());
        }
    }

    public static void eliminarUnAlumnoDelRegistro() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Listado actual de alumnos:");
        mostrarLaListaDeAlumnosRegistrados();

        System.out.println("Introduzca el DNI del alumno al que quiere eliminar");
        String dniEliminar = scanner.nextLine();

        File inputFile = new File("registro.txt");
        File tempFile = new File("temp.txt");

        try {
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String linia;

            while ((linia = br.readLine()) != null) {
                String[] datos = linia.split(",");

                String dni = datos[4];
                if (!dni.equalsIgnoreCase(dniEliminar)) {
                    bw.write(linia);
                    bw.newLine();
                }
            System.out.println("Alumno eliminado con exito");
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);
            
        } catch (IOException e) {
            System.out.println("Error al eliminar el alumno: " + e.getMessage());
        }
    }

    public static void buscarUnAlumnoPorSuDni() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduzca el DNI del alumno que desea buscar ");

        String dniBuscar = scanner.nextLine();

        try {
            FileReader fr = new FileReader("registro.txt");
            BufferedReader br = new BufferedReader(fr);

            String linia;

            while ((linia = br.readLine()) != null) {
                String[] datos = linia.split(",");

                String dni = datos[4];
                if (dni.equalsIgnoreCase(dniBuscar)) {
                    System.out.println(linia);
                }
            }
            br.close();

        } catch (IOException e) {
            System.out.println("Error al buscar el alumno: " + e.getMessage());

        }

    }

    public static void main(String[] args) {

        int opcion;

        do {
            opcion = menu();

            switch (opcion) {

                case 1:
                    agregarUnNuevoAlumnoAlArchivo();
                    break;

                case 2:
                    mostrarLaListaDeAlumnosRegistrados();
                    break;

                case 3:
                    eliminarUnAlumnoDelRegistro();
                    break;

                case 4:
                    buscarUnAlumnoPorSuDni();
                    break;

                case 5:
                    System.out.println("Salir del programa");
                    break;
            }

        } while (opcion != 5);
    }

}
