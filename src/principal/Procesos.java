package principal;

import modelo.ModeloDatos;
import clases.*;
import java.util.*;

public class Procesos {
    private ModeloDatos modelo;
    private Scanner sc = new Scanner(System.in);

    public Procesos() {
        modelo = new ModeloDatos();
        menu();
    }

    private void menu() {
        int opc = -1;
        while (opc != 0) {
            System.out.println("\n== MENÚ ==");
            System.out.println("1. Registrar Paciente");
            System.out.println("2. Registrar Empleado Eventual");
            System.out.println("3. Registrar Empleado Planilla");
            System.out.println("4. Registrar Médico");
            System.out.println("5. Registrar Cita Médica");
            System.out.println("6. Imprimir Pacientes");
            System.out.println("7. Imprimir Empleados Eventuales");
            System.out.println("8. Imprimir Empleados por Planilla (y mostrar médicos)");
            System.out.println("9. Imprimir Médicos");
            System.out.println("10. Imprimir Citas");
            System.out.println("11. Consultar por DNI");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            try {
                opc = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Intente nuevamente.");
                continue;
            }

            switch (opc) {
                case 1: registrarPaciente(); break;
                case 2: registrarEmpleadoEventual(); break;
                case 3: registrarEmpleadoPlanilla(); break;
                case 4: registrarMedico(); break;
                case 5: registrarCita(); break;
                case 6: modelo.imprimirPacientes(); break;
                case 7: modelo.imprimirEmpleadosEventuales(); break;
                case 8: modelo.imprimirEmpleadosPlanillaYEemergicos(); break;
                case 9: modelo.imprimirMedicos(); break;
                case 10: modelo.imprimirCitas(); break;
                case 11: consultaPorDni(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción no válida"); break;
            }
        }
    }

    private void registrarPaciente() {
        try {
            System.out.println("-- Registrar Paciente --");
            System.out.print("DNI: "); String dni = sc.nextLine();
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Apellido: "); String apellido = sc.nextLine();
            System.out.print("Fecha Nac (dd-mm-yyyy): "); String fn = sc.nextLine();
            System.out.print("Dirección: "); String dir = sc.nextLine();
            System.out.print("Ciudad: "); String ciudad = sc.nextLine();
            System.out.print("Número Historia Clínica: "); String numHist = sc.nextLine();
            System.out.print("Sexo: "); String sexo = sc.nextLine();
            System.out.print("Grupo Sanguíneo: "); String gs = sc.nextLine();
            List<String> alergias = new ArrayList<>();
            System.out.print("¿Tiene alergias? (s/n): "); String r = sc.nextLine();
            if (r.equalsIgnoreCase("s")) {
                System.out.println("Ingrese alergias separadas por coma:");
                String line = sc.nextLine();
                for (String a : line.split(",")) alergias.add(a.trim());
            }
            Paciente p = new Paciente();
            p.registrarDatosPaciente(dni, nombre, apellido, fn, dir, ciudad, numHist, sexo, gs, alergias);
            modelo.registrarPaciente(p);
        } catch (Exception e) {
            System.out.println("Error al registrar paciente: " + e.getMessage());
        }
    }

    private void registrarEmpleadoEventual() {
        try {
            System.out.println("-- Registrar Empleado Eventual --");
            System.out.print("DNI: "); String dni = sc.nextLine();
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Apellido: "); String apellido = sc.nextLine();
            System.out.print("Fecha Nac: "); String fn = sc.nextLine();
            System.out.print("Dirección: "); String dir = sc.nextLine();
            System.out.print("Ciudad: "); String ciudad = sc.nextLine();
            System.out.print("Código Empleado: "); String cod = sc.nextLine();
            System.out.print("Horas Extras (número): "); int horas = Integer.parseInt(sc.nextLine());
            System.out.print("Fecha Ingreso: "); String fi = sc.nextLine();
            System.out.print("Área: "); String area = sc.nextLine();
            System.out.print("Cargo: "); String cargo = sc.nextLine();
            System.out.print("Honorarios por hora (decimal): "); double honor = Double.parseDouble(sc.nextLine());
            System.out.print("Fecha término contrato: "); String ft = sc.nextLine();

            EmpleadoEventual e = new EmpleadoEventual();
            e.registrarEvento(dni, nombre, apellido, fn, dir, ciudad, cod, horas, fi, area, cargo, honor, ft);
            modelo.registrarEmpleadoEventual(e);
        } catch (Exception e) {
            System.out.println("Error al registrar empleado eventual: " + e.getMessage());
        }
    }

    private void registrarEmpleadoPlanilla() {
        try {
            System.out.println("-- Registrar Empleado Planilla --");
            System.out.print("DNI: "); String dni = sc.nextLine();
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Apellido: "); String apellido = sc.nextLine();
            System.out.print("Fecha Nac: "); String fn = sc.nextLine();
            System.out.print("Dirección: "); String dir = sc.nextLine();
            System.out.print("Ciudad: "); String ciudad = sc.nextLine();
            System.out.print("Código Empleado: "); String cod = sc.nextLine();
            System.out.print("Horas Extras (número): "); int horas = Integer.parseInt(sc.nextLine());
            System.out.print("Fecha Ingreso: "); String fi = sc.nextLine();
            System.out.print("Área: "); String area = sc.nextLine();
            System.out.print("Cargo: "); String cargo = sc.nextLine();
            System.out.print("Salario Mensual (decimal): "); double sal = Double.parseDouble(sc.nextLine());
            System.out.print("% adicional por hora extra (decimal): "); double porc = Double.parseDouble(sc.nextLine());

            EmpleadoPlanilla ep = new EmpleadoPlanilla();
            ep.registrarPlanilla(dni, nombre, apellido, fn, dir, ciudad, cod, horas, fi, area, cargo, sal, porc);
            modelo.registrarEmpleadoPlanilla(ep);
        } catch (Exception e) {
            System.out.println("Error al registrar empleado por planilla: " + e.getMessage());
        }
    }

    private void registrarMedico() {
        try {
            System.out.println("-- Registrar Médico --");
            System.out.print("DNI: "); String dni = sc.nextLine();
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Apellido: "); String apellido = sc.nextLine();
            System.out.print("Fecha Nac: "); String fn = sc.nextLine();
            System.out.print("Dirección: "); String dir = sc.nextLine();
            System.out.print("Ciudad: "); String ciudad = sc.nextLine();
            System.out.print("Código Empleado: "); String cod = sc.nextLine();
            System.out.print("Horas Extras (número): "); int horas = Integer.parseInt(sc.nextLine());
            System.out.print("Fecha Ingreso: "); String fi = sc.nextLine();
            System.out.print("Área: "); String area = sc.nextLine();
            System.out.print("Cargo: "); String cargo = sc.nextLine();
            System.out.print("Salario Mensual (decimal): "); double sal = Double.parseDouble(sc.nextLine());
            System.out.print("% adicional por hora extra (decimal): "); double porc = Double.parseDouble(sc.nextLine());
            System.out.print("Especialidad: "); String esp = sc.nextLine();
            System.out.print("Número Consultorio: "); String nc = sc.nextLine();

            Medico m = new Medico();
            m.registrarMedico(dni, nombre, apellido, fn, dir, ciudad, cod, horas, fi, area, cargo, sal, porc, esp, nc);
            modelo.registrarMedico(m);
        } catch (Exception e) {
            System.out.println("Error al registrar médico: " + e.getMessage());
        }
    }

    private void registrarCita() {
        try {
            System.out.println("-- Registrar Cita Médica --");
            System.out.print("DNI Paciente: "); String dniP = sc.nextLine();
            Paciente p = modelo.consultarPaciente(dniP);
            if (p == null) {
                System.out.println("Paciente no encontrado. Debe registrar el paciente primero.");
                return;
            }
            System.out.print("Nombre del médico (DNI): "); String dniM = sc.nextLine();
            Medico m = modelo.consultarMedico(dniM);
            if (m == null) {
                System.out.println("Médico no encontrado. Debe registrar el médico primero.");
                return;
            }
            System.out.print("Servicio: "); String servicio = sc.nextLine();
            System.out.print("Fecha (dd-mm-yyyy): "); String fecha = sc.nextLine();
            System.out.print("Hora (HH:mm): "); String hora = sc.nextLine();
            CitaMedica c = new CitaMedica(p, m, fecha, hora, servicio);
            modelo.registrarCita(c);
        } catch (Exception e) {
            System.out.println("Error al registrar cita: " + e.getMessage());
        }
    }

    private void consultaPorDni() {
        System.out.println("-- Consultar por DNI --");
        System.out.print("Ingrese DNI: ");
        String dni = sc.nextLine();
        Paciente p = modelo.consultarPaciente(dni);
        if (p != null) { p.imprimirDatosPersona("Paciente encontrado:"); return; }
        EmpleadoEventual ee = modelo.consultarEmpleadoEventual(dni);
        if (ee != null) { ee.imprimirDatosPersona("Empleado eventual encontrado:"); return; }
        EmpleadoPlanilla ep = modelo.consultarEmpleadoPlanilla(dni);
        if (ep != null) { ep.imprimirDatosPersona("Empleado por planilla encontrado:"); return; }
        Medico m = modelo.consultarMedico(dni);
        if (m != null) { m.imprimirDatosPersona("Médico encontrado:"); return; }
        System.out.println("No se encontró ninguna persona con DNI " + dni);
    }
}
