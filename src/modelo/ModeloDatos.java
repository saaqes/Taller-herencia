package modelo;

import clases.*;
import java.util.*;

public class ModeloDatos {
    private Map<String, Paciente> pacientes = new HashMap<>();
    private Map<String, EmpleadoEventual> empleadosEventuales = new HashMap<>();
    private Map<String, EmpleadoPlanilla> empleadosPlanilla = new HashMap<>();
    private Map<String, Medico> medicos = new HashMap<>();
    private List<CitaMedica> citas = new ArrayList<>();

    public ModeloDatos() {}

    // Registro con validación de duplicados
    public boolean registrarPaciente(Paciente p) {
        if (p == null || p.getDni() == null) return false;
        if (pacientes.containsKey(p.getDni())) {
            System.out.println("⚠️ El paciente con DNI " + p.getDni() + " ya está registrado.");
            return false;
        }
        pacientes.put(p.getDni(), p);
        System.out.println("✅ Paciente registrado.");
        return true;
    }

    public boolean registrarEmpleadoEventual(EmpleadoEventual e) {
        if (e == null || e.getDni() == null) return false;
        if (empleadosEventuales.containsKey(e.getDni()) || empleadosPlanilla.containsKey(e.getDni()) || medicos.containsKey(e.getDni())) {
            System.out.println("⚠️ Empleado con DNI " + e.getDni() + " ya existe.");
            return false;
        }
        empleadosEventuales.put(e.getDni(), e);
        System.out.println("✅ Empleado eventual registrado.");
        return true;
    }

    public boolean registrarEmpleadoPlanilla(EmpleadoPlanilla e) {
        if (e == null || e.getDni() == null) return false;
        if (empleadosPlanilla.containsKey(e.getDni()) || empleadosEventuales.containsKey(e.getDni()) || medicos.containsKey(e.getDni())) {
            System.out.println("⚠️ Empleado con DNI " + e.getDni() + " ya existe.");
            return false;
        }
        empleadosPlanilla.put(e.getDni(), e);
        System.out.println("✅ Empleado por planilla registrado.");
        return true;
    }

    public boolean registrarMedico(Medico m) {
        if (m == null || m.getDni() == null) return false;
        if (medicos.containsKey(m.getDni()) || empleadosPlanilla.containsKey(m.getDni()) || empleadosEventuales.containsKey(m.getDni())) {
            System.out.println("⚠️ Médico con DNI " + m.getDni() + " ya existe.");
            return false;
        }
        medicos.put(m.getDni(), m);
        empleadosPlanilla.put(m.getDni(), m); // also appear as planilla
        System.out.println("✅ Médico registrado.");
        return true;
    }

    public boolean registrarCita(CitaMedica c) {
        if (c == null) return false;
        citas.add(c);
        System.out.println("✅ Cita registrada.");
        return true;
    }

    // Consultas individuales
    public Paciente consultarPaciente(String dni) { return pacientes.get(dni); }
    public EmpleadoEventual consultarEmpleadoEventual(String dni) { return empleadosEventuales.get(dni); }
    public EmpleadoPlanilla consultarEmpleadoPlanilla(String dni) { return empleadosPlanilla.get(dni); }
    public Medico consultarMedico(String dni) { return medicos.get(dni); }

    // Impresión con validaciones
    public Map<String, Paciente> getPacientes() { return pacientes; }
    public Map<String, EmpleadoEventual> getEmpleadosEventuales() { return empleadosEventuales; }
    public Map<String, EmpleadoPlanilla> getEmpleadosPlanilla() { return empleadosPlanilla; }
    public Map<String, Medico> getMedicos() { return medicos; }
    public List<CitaMedica> getCitas() { return citas; }

    public void imprimirPacientes() {
        if (pacientes.isEmpty()) { System.out.println("No hay pacientes."); return; }
        for (Paciente p : pacientes.values()) p.imprimirDatosPersona("Paciente:");
    }

    public void imprimirEmpleadosEventuales() {
        if (empleadosEventuales.isEmpty()) { System.out.println("No hay empleados eventuales."); return; }
        for (EmpleadoEventual e : empleadosEventuales.values()) e.imprimirDatosPersona("Empleado eventual:");
    }

    public void imprimirEmpleadosPlanillaYEemergicos() {
        if (empleadosPlanilla.isEmpty() && medicos.isEmpty()) { System.out.println("No hay empleados por planilla ni médicos."); return; }
        System.out.println(">>> Empleados por Planilla:");
        for (EmpleadoPlanilla e : empleadosPlanilla.values()) e.imprimirDatosPersona("Empleado por planilla:");
        System.out.println("\n>>> Médicos registrados:");
        for (Medico m : medicos.values()) m.imprimirDatosPersona("Médico:");
    }

    public void imprimirMedicos() {
        if (medicos.isEmpty()) { System.out.println("No hay médicos."); return; }
        for (Medico m : medicos.values()) m.imprimirDatosPersona("Médico:");
    }

    public void imprimirCitas() {
        if (citas.isEmpty()) { System.out.println("No hay citas registradas."); return; }
        for (CitaMedica c : citas) c.imprimirCita();
    }
}
