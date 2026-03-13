public class ControlEscolar {
    private Alumno alumno1;
    private Alumno alumno2;

    //constructor
    public ControlEscolar(){
        this.alumno1 = new Alumno();
        this.alumno2 = new Alumno();
    }
    
    //
    public void setAlumno1(Alumno a) { this.alumno1 = a;}
    public void setAlumno2(Alumno a) { this.alumno2 = a;}

    // promedio
    public double calcularPromedioGrupo(){
        return (alumno1.Promedio() + alumno2.Promedio()) / 2.0;
    }
    //imprimir reportre
    public void mostrarReporte(){
        System.out.println("\n REPORTE ");
        System.out.println(alumno1.resumen());
        System.out.println(alumno2.resumen());
        System.out.println("Promedio del grupo: " + String.format("%2f", calcularPromedioGrupo()));
    }
}
