public class Cita {
    Medico doctor;
    Paciente paciente;
    String fecha;
    String hora;

    void consultarCita() {
        System.out.println("Cita programada con el doctor. " + doctor.nombre + " para el paciente " + paciente.nombre + " el dia " + " a las " + hora);

    }
}
