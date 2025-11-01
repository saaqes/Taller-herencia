package clases;

import java.util.ArrayList;
import java.util.List;

public class Paciente extends Persona {
    private String numeroHistoriaClinica;
    private String sexo;
    private String grupoSanguineo;
    private List<String> alergias = new ArrayList<>();

    public Paciente() {}

    public void registrarDatosPaciente(String dni, String nombre, String apellido, String fechaNacimiento, String direccion, String ciudad,
                                       String numeroHistoriaClinica, String sexo, String grupoSanguineo, List<String> alergias) {
        super.registrarDatos(dni, nombre, apellido, fechaNacimiento, direccion, ciudad);
        this.numeroHistoriaClinica = numeroHistoriaClinica;
        this.sexo = sexo;
        this.grupoSanguineo = grupoSanguineo;
        if (alergias != null) this.alergias = alergias;
    }

    @Override
    public void imprimirDatosPersona(String datos) {
        System.out.println("---- Paciente ----");
        super.imprimirDatosPersona(datos);
        System.out.println("Historia Clínica: " + numeroHistoriaClinica);
        System.out.println("Sexo: " + sexo);
        System.out.println("Grupo Sanguíneo: " + grupoSanguineo);
        System.out.println("Alergias:");
        if (alergias.isEmpty()) {
            System.out.println("  Ninguna registrada");
        } else {
            for (String a : alergias) {
                System.out.println("  - " + a);
            }
        }
    }

    public String getNumeroHistoriaClinica() { return numeroHistoriaClinica; }
    public void setNumeroHistoriaClinica(String numeroHistoriaClinica) {
        try {
            if (numeroHistoriaClinica == null || numeroHistoriaClinica.trim().isEmpty())
                throw new IllegalArgumentException("Número de historia clínica inválido.");
            this.numeroHistoriaClinica = numeroHistoriaClinica;
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
