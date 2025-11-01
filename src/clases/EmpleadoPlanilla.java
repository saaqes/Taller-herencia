package clases;

public class EmpleadoPlanilla extends Empleado {
    private double salarioMensual;
    private double porcentajeHoraExtra;

    public EmpleadoPlanilla() {}

    public void registrarPlanilla(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                                  String codigoEmpleado, int horasExtras, String fechaIngreso, String area, String cargo,
                                  double salarioMensual, double porcentajeHoraExtra) {
        super.registrarEmpleado(dni, nombre, apellido, fechaNacimiento, direccion, ciudad, codigoEmpleado, horasExtras, fechaIngreso, area, cargo);
        this.salarioMensual = salarioMensual;
        this.porcentajeHoraExtra = porcentajeHoraExtra;
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        System.out.println("---- Empleado Planilla ----");
        super.imprimirDatosPersona(datos);
        System.out.println("Salario Mensual: " + salarioMensual);
        System.out.println("Porc. Hora Extra: " + porcentajeHoraExtra);
    }
}
