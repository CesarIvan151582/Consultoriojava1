


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static List<Medico> listaMedicos=new ArrayList<Medico>();
        static List<Paciente> listaPacientes = new ArrayList<>();
        static List<Cita> listaCitas = new ArrayList<>();

    public static void main(String[] args) {
        String USUARIO_DEFAULT="CesarIvan";
        String PASSWORD_DEFAULT="201909";
        Scanner entrada = new Scanner(System.in);
        Usuario usuario = new Usuario();
        Integer accion=0;
        System.out.println("Introduce el usuario:");
        usuario.usuario = entrada.nextLine();
        System.out.println("Introduce la contraseña:");
        usuario.password = entrada.nextLine();

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        if (usuario.esDatosValidos(USUARIO_DEFAULT,PASSWORD_DEFAULT)) {
            System.out.println("----------Bienvenido al Consultorio version 1.0----------");
            while (accion !=7) {
                System.out.println("------------------------");
                entrada = new Scanner(System.in);
                accion = 0;
                menu();
                accion=entrada.nextInt();
                aplicarAccion(accion);
            }
        }else{
            System.out.println("Error de credenciales");
        }
    }

    static void menu() {
        System.out.println("1.-Dar de alta medico");
        System.out.println("2.-Dar de alta paciente");
        System.out.println("3.-Crear cita");
        System.out.println("4.-Mostrar medicos");
        System.out.println("5.-Mostrar pacientes");
        System.out.println("6.-Mostrar citas");
        System.out.println("7.-Salir");
        System.out.println("Escribe la opcion:");
    }

    static void aplicarAccion(Integer accion) {
        switch (accion) {
            case 1:
                darAltaMedico();
                break;
            case 2:
                darAltaPaciente();
                break;
            case 3:
                crearCita();
                break;
            case 4:
                mostrarMedicos();
                break;
            case 5:
                mostrarPaciente();
                break;
            case 6:
                mostrarCita();
                break;
        }

    }

    static void darAltaMedico(){
        Scanner entrada=new Scanner(System.in);
        System.out.println("----------Dar de alta medico----------");
        Medico medico =new Medico();
        System.out.println("Nombre:");
        medico.nombre= entrada.nextLine();
        System.out.println("Especialidad:");
        medico.especialidad=entrada.nextLine();
        listaMedicos.add(medico);

    }

    static void darAltaPaciente() {
        Scanner entrada=new Scanner(System.in);
        System.out.println("------------Dar de alta paciente----------");
        Paciente paciente =new Paciente();
        System.out.println("Nombre:");
        paciente.nombre = entrada.nextLine();
        System.out.println("Edad:");
        paciente.edad = entrada.nextLine();
        entrada.nextLine();
        System.out.println("-----Tipo-----:");
        paciente.tipo = entrada.nextLine();
        listaPacientes.add(paciente);
    }

    static void crearCita() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("-----Crear cita-----");

        if (listaMedicos.isEmpty() || listaPacientes.isEmpty()) {
            System.out.println("Debe haber al menos un medico y un paciente registrados.");
            return;
        }

        System.out.println("Seleccione el indice del medico:");
        for (int i = 0; i <listaMedicos.size(); i++) {
            System.out.println(i + ". " + listaMedicos.get(i).nombre + " - " + listaMedicos.get(i).especialidad);
        }
        int indiceMedico = entrada.nextInt();

        System.out.println("Seleccione el indice del paciente:");
        for (int i = 0; i< listaPacientes.size(); i++) {
            System.out.println(i + " . " + listaPacientes.get(i).nombre + " - " + listaPacientes.get(i).tipo);
        }
        int indicePaciente = entrada.nextInt();
        entrada.nextLine();

        System.out.println("Fecha de la cita (dd/mm/aaaa:");
        String fecha = entrada.nextLine();
        System.out.println("Hora de la cita (hh:mm):");
        String hora = entrada.nextLine();

        Cita cita = new Cita();
        cita.doctor = listaMedicos.get(indiceMedico);
        cita.paciente = listaPacientes.get(indicePaciente);
        cita.fecha = fecha;
        cita.hora= hora;

        listaCitas.add(cita);
    }

    static void mostrarMedicos() {
        System.out.println("----------Mostrar medico----------");
        for (Medico medico : listaMedicos){
            System.out.println("Nombre: "+medico.nombre);
            System.out.println("Especialidad: "+medico.especialidad);

        }
    }

    static void mostrarPaciente() {
        System.out.println("----------Mostrar paciente----------");
        for (Paciente paciente : listaPacientes) {
            System.out.println("Nombre: " + paciente.nombre);
            System.out.println("Edad: " + paciente.edad);
            System.out.println("Tipo: " + paciente.tipo);
            System.out.println("----------------------");
        }
    }

    static void mostrarCita() {
        System.out.println("----------Mostrar cita----------");
        for (Cita cita : listaCitas) {
            System.out.println("Doctor: " + cita.doctor.nombre + "(" + cita.doctor.especialidad + ")");
            System.out.println("Paciente: " + cita.paciente.nombre + "(" + cita.paciente.tipo + ")");
            System.out.println("Fecha: " + cita.fecha);
            System.out.println("Hora: " + cita.hora);
            System.out.println("---------------------------");

        }

    }
}

