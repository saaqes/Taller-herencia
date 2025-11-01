package clases;

public class Medico extends EmpleadoPlanilla {
    private String especialidad;
    private String numeroConsultorio;

    public Medico() {}

    public void registrarMedico(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                                String codigoEmpleado, int horasExtras, String fechaIngreso, String area, String cargo,
                                double salarioMensual, double porcentajeHoraExtra, String especialidad, String numeroConsultorio) {
        super.registrarPlanilla(dni, nombre, apellido, fechaNacimiento, direccion, ciudad, codigoEmpleado, horasExtras, fechaIngreso, area, cargo, salarioMensual, porcentajeHoraExtra);
        this.especialidad = especialidad;
        this.numeroConsultorio = numeroConsultorio;
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        System.out.println("---- Médico ----");
        super.imprimirDatosPersona(datos);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Número Consultorio: " + numeroConsultorio);
    }
}
