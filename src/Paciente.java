public class Paciente {
    String nombre;
    String edad;
    String tipo;

    void consultarMedico() {
        System.out.println("El paciente " + nombre + " puede consultar a un medico segun su tipo de cita: " + tipo);
    }
}

