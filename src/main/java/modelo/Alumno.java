/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;


/**
 *
 * @author steph
 */
public class Alumno {

    private String nombre;
    private String apellido;
    private int edad;
    private String cursos;
    private String DNI;
   

    public Alumno(String nombre, String apellido, int edad, String cursos, String DNI) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.cursos = cursos;
        this.DNI = DNI;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getCursos() {
        return cursos;
    }

    public void setCursos(String cursos) {
        this.cursos = cursos;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    @Override
    public String toString() {
        return nombre + ";" + apellido + ";" + edad + ";" + cursos + ";" + DNI;
    }
    
    public void toFile(String curso){
        
    }

   
}
