
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static List<Medico> listaMedicos=new ArrayList<Medico>();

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
        System.out.println("Dar de alta paciente");
    }

    static void crearCita(){
        System.out.println("Crear cita");
    }

    static void mostrarMedicos() {
        System.out.println("----------Mostrar medico----------");
        for (Medico medico : listaMedicos){
            System.out.println("Nombre: "+medico.nombre);
            System.out.println("Especialidad: "+medico.especialidad);

        }
    }

    static void mostrarPaciente() {
        System.out.println("Mostrar paciente");
    }

    static void mostrarCita() {
        System.out.println("Mostrar cita");
    }
}

