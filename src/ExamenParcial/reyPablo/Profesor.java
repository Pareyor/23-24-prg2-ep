package reyPablo;
public class Profesor{
private String nombre;
private String apellido;
private String documentoIdentidad;
public Profesor(String nombre,String apellido,String documentoIdentidad){
this.nombre=nombre;
this.apellido=apellido;
this.dni=dni;
}
public void mostrarInformacionProfesor(){
    System.out.println("Nombre del profesor: " + nombre + " " +apellido+" - NIE: " + documentoIdentidad );
}
}