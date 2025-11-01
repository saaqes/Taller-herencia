package clases;

public class Persona {
    private String dni;
    private String nombre;
    private String apellido;
    private String fechaNacimiento;
    private String direccion;
    private String ciudad;

    public Persona() {}

    public Persona(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    public void registrarDatos(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    public void imprimirDatosPersona(String datos) {
        System.out.println(datos);
        System.out.println("DNI: " + dni);
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Fecha Nac.: " + fechaNacimiento);
        System.out.println("Dirección: " + direccion);
        System.out.println("Ciudad: " + ciudad);
    }

    // getters and setters with basic validation
    public String getDni() { return dni; }
    public void setDni(String dni) {
        if (dni == null || dni.trim().isEmpty()) throw new IllegalArgumentException("DNI inválido");
        this.dni = dni;
    }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre inválido");
        this.nombre = nombre;
    }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
}
