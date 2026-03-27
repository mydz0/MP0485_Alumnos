/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vista;

import controlador.GestionAlumnos;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author steph
 */
public class RegistroAlumnos {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int opc;
        boolean exit = false;

        do {
            opc = GestionAlumnos.menu();
            switch (opc) {
                case 1:
                    GestionAlumnos.agregarAlumno();
                    break;

                case 2:
                    GestionAlumnos.mostrarlista();
                    break;

                case 3:
                    GestionAlumnos.eliminarAlumno();
                    break;

                case 4:
                    System.out.println("Introduce DNI del alumno");
                    String alumno = sc.nextLine();
                    GestionAlumnos.buscarAlumno(alumno);
                    break;

                case 5:
                    exit = true;
                    break;
            }
        } while (!exit);
    }

}
