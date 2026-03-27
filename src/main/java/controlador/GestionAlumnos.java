/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import modelo.Alumno;

/**
 *
 * @author steph
 */
public class GestionAlumnos {

    private static ArrayList<Alumno> listaAlumnos = new ArrayList<>();
    private static final String RUTA = "C:/Users/steph/OneDrive/Escritorio/programming/alumnoRegistro/registro.txt";

    public static int menu() {
        //menú de opciones que permitirá al usuario seleccionar las siguientes acciones
        Scanner sc = new Scanner(System.in);
        System.out.println("Escoge una opcion");
        System.out.println("1. Agregar un nuevo alumno al registro");
        System.out.println("2. Mostrar la lista de alumnos registrados");
        System.out.println("3. Eliminar un alumno del registro");
        System.out.println("4. Buscar un alumno por su DNI");
        System.out.println("5. Salir del programa.");
        int opc = sc.nextInt();
        return opc;
    }

    public static void agregarAlumno() {
        Scanner sc = new Scanner(System.in);
        //Solicitar al usuario que ingrese los datos del alumno
        System.out.println("Insrte los datos");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Apellido: ");
        String apell = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Cursos: ");
        String cursos = sc.nextLine();
        System.out.print("DNI: ");
        String dni = sc.nextLine();

        //Crear un objeto de la clase "Alumno"
        Alumno a = new Alumno(nombre, apell, edad, cursos, dni);
        //GUARDAR EN UN ARRAYLIST LOS ALUMNOS, SOLO REGISTRA EL ULTIMO ALUMNO QUE SE HA INTRODUCIDO
        //crear y guardar la información en el archivo "registro.txt"
        boolean alumnoExiste = false;

        //comprobar duplicados de dni, un id no puede ser compartido por una misma persona
        for (Alumno alumno : listaAlumnos) {
            if (alumno.getDNI().equalsIgnoreCase(dni)) {
                alumnoExiste = true;
                break;
            }
        }

        if (!alumnoExiste) {
            listaAlumnos.add(a);

            try {
                //creacion carpeta
                File folder = new File("C:/Users/steph/OneDrive/Escritorio/programming/alumnoRegistro");
                if (!folder.exists()) {
                    //si la carpeta no existe la crea
                    folder.mkdirs();
                }

                //creacion archivo dentro de carpeta
                File file = new File(folder, "registro.txt");
                file.createNewFile();
                //stream conectado al fichero a escribir
                FileWriter fw = new FileWriter(file);
                //almacena datos hacia el stream
                BufferedWriter bf = new BufferedWriter(fw);
                //guardar datos en el documento txt
                for (Alumno alumno : listaAlumnos) {
                    //añade los alumnos asc
                    bf.write(alumno.toString());
                    bf.newLine();
                }

                //envia los datos que quedan al buffer
                bf.close();  // must close manually
                System.out.println("Successfully wrote to the file.");
            } catch (IOException e) {
                System.out.println("An error occurred.");
            }

        } else {
            System.out.println("Alumno ya existe");
        }

    }

    public static void mostrarlista() {
        //funciona pero seria ideal crear una carpeta en el escritorio
        File file = new File(RUTA);

        // try-with-resources: Scanner will be closed automatically
        //scans the file, and prints out the content
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String info = scan.nextLine();
                System.out.println(info);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
        }
    }

    public static void eliminarAlumno() throws FileNotFoundException, IOException {
        Scanner sc = new Scanner(System.in);

        //mostrar primero el listado de alumnos, luego hacer el proceso de eliminación
        File file = new File(RUTA);

        // try-with-resources: Scanner will be closed automatically
        //scans the file, and prints out the content
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String info = scan.nextLine();
                System.out.println(info);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
        }

        System.out.println("Introduce DNI de alumno");
        String dni = sc.nextLine();

        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains(dni)) {
                    content.append(line).append(System.lineSeparator());
                }
            }
        }

        try (FileWriter fw = new FileWriter(file)) {
            fw.write(content.toString());
        }

        /*String contenido = "";
        String linea;

        //BufferedReader br = new BufferedReader();

        while ((linea = br.readLine()) != null) {
            if (!linea.contains(dni)) {
                contenido += linea + System.lineSeparator();
            }
        }*/
    }

    public static void buscarAlumno(String alumno) {
        File file = new File(RUTA);
        boolean found = false;
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] datos = line.split(",");

                //.trim(), quita los espacios entre las comas
                if (datos.length > 4 && datos[4].trim().equalsIgnoreCase(alumno.trim())) {
                    System.out.println(line);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Alumno no existe");
            }

        } catch (FileNotFoundException e) {
            System.out.println("An error occurred");
        }

    }
}
