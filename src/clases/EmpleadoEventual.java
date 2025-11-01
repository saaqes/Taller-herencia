package clases;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    public EmpleadoEventual() {}

    public void registrarEvento(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                                String codigoEmpleado, int horasExtras, String fechaIngreso, String area, String cargo,
                                double honorariosPorHora, String fechaTerminoContrato) {
        super.registrarEmpleado(dni, nombre, apellido, fechaNacimiento, direccion, ciudad, codigoEmpleado, horasExtras, fechaIngreso, area, cargo);
        this.honorariosPorHora = honorariosPorHora;
        this.fechaTerminoContrato = fechaTerminoContrato;
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        System.out.println("---- Empleado Eventual ----");
        super.imprimirDatosPersona(datos);
        System.out.println("Honorarios/Hora: " + honorariosPorHora);
        System.out.println("Fecha Término Contrato: " + fechaTerminoContrato);
    }
}
