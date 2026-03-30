/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mp0485ra5p2_alumnos.pdf;

/**
 *
 * @author chenj
 */
public class Alumno {
    
    private String nombre;
    private String apellido;
    private int edad;
    private String curso;
    private String dni;
    
    public Alumno(String nombre, String apellido, int edad, String curso, String dni){
        
        this.nombre=nombre;
        this.apellido=apellido;
        this.edad=edad;
        this.curso=curso;
        this.dni=dni;
        
    }
    
      public String getNombre(){
          return nombre;
      }
      
      public void setNombre (String nombre){
          this.nombre=nombre;
      }
      
      public String getApellido(){
          return apellido;
      }
      
      public void setApellido (String apellido){
          this.apellido=apellido;
      }
      
      public int getEdat(){
          return edad;
      }
      
      public void setEdat (int edad){
          this.edad=edad;
      }
      
      public String getCurso(){
          return curso;
      }
      
      public void setCurso (String curso){
          this.curso=curso;
      }
      
      public String getDni(){
          return dni;
      }
    
      public void setDni (String dni){
          this.dni=dni;
      }
}

