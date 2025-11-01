package clases;

public class Empleado extends Persona {
    private String codigoEmpleado;
    private int horasExtras;
    private String fechaIngreso;
    private String area;
    private String cargo;

    public Empleado() {}

    public void registrarEmpleado(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                                  String codigoEmpleado, int horasExtras, String fechaIngreso, String area, String cargo) {
        super.registrarDatos(dni, nombre, apellido, fechaNacimiento, direccion, ciudad);
        this.codigoEmpleado = codigoEmpleado;
        this.horasExtras = horasExtras;
        this.fechaIngreso = fechaIngreso;
        this.area = area;
        this.cargo = cargo;
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        System.out.println("---- Empleado ----");
        super.imprimirDatosPersona(datos);
        System.out.println("Código Empleado: " + codigoEmpleado);
        System.out.println("Horas Extras: " + horasExtras);
        System.out.println("Fecha Ingreso: " + fechaIngreso);
        System.out.println("Área: " + area);
        System.out.println("Cargo: " + cargo);
    }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public int getHorasExtras() { return horasExtras; }
    public void setHorasExtras(int horasExtras) { this.horasExtras = horasExtras; }
}
