package modelo;

public class Persona {
    private String nombre;
    private String carrera;
    private int semestre;
    private int edad;
    private String genero;
    private String correo;
    private int numero;
    
    // Constructor
    public Persona(String nombre, int semestre, String carrera, String genero, String correo, int edad, int numero) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.semestre = semestre;
        this.edad = edad;
        this.genero = genero;
        this.correo = correo;
        this.numero = numero;
        
    }
    
    // Getters
    public String getNombre() { 
        return nombre; 
    }
    
    public String getCarrera() {
        return carrera;
    }

    public int getSemestre() {
        return semestre;
    }
    
    public int getEdad() { 
        return edad; 
    }
    
    public String getGenero() { 
        return genero; 
    }
    
    public String getCorreo() { 
        return correo; 
    }

    public int getNumero() {
        return numero;
    }
    
    
    // Setters
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    
    public void setEdad(int edad) { 
        this.edad = edad; 
    }
    
    public void setGenero(String genero) { 
        this.genero = genero; 
    }
    
    public void setCorreo(String correo) { 
        this.correo = correo; 
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
    
    @Override
    public String toString() {
        return nombre + "," + carrera + "," + semestre + "," + edad + "," + genero + "," + correo + "," + numero;
    }
}