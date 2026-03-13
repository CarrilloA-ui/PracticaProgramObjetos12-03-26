import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ControlEscolar control = new ControlEscolar();

        //para el primer alumno
        System.out.println("CAPTURA ALUMNO 1");
        System.out.print("Matrícula: ");
        String mat1 = sc.nextLine();
        System.out.print("Nombre: ");
        String nom1 = sc.nextLine();
        System.out.print("Calif 1: ");
        double c1a1 = sc.nextDouble();
        System.out.print("Calif 2: ");
        double c2a1 = sc.nextDouble();
        System.out.print("Calif 3: ");
        double c3a1 = sc.nextDouble();

        sc.nextLine();

        // c1a1 es la calificación 1 de alumno 1
        // c= calificación / a= alumno
        Alumno a1 = new Alumno(mat1, nom1, c1a1, c2a1, c3a1);
        control.setAlumno1(a1);

        //segundo Alumno
        System.out.println("\nCAPTURA ALUMNO 2");
        System.out.print("Matrícula: ");
        String mat2 = sc.nextLine();
        System.out.print("Nombre: ");
        String nom2 = sc.nextLine();
        System.out.print("Calif 1: ");
        double c1a2 = sc.nextDouble();
        System.out.print("Calif 2: ");
        double c2a2 = sc.nextDouble();
        System.out.print("Calif 3: ");
        double c3a2 = sc.nextDouble();

        Alumno a2 = new Alumno(mat2, nom2, c1a2, c2a2, c3a2);
        control.setAlumno2(a2);

        //imprimir
        control.mostrarReporte();
        sc.close();
    }
}
