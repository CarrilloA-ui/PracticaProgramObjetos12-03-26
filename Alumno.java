public class Alumno {
    private String matricula;
    private String nombre;
    private double calif1;
    private double calif2;
    private double calif3;
    //
    //constructor}
    public Alumno(){
        this.matricula = "sin matricula";
        this.nombre = "sin nombre";
        this.calif1 = 0;
        this.calif2 = 0;
        this.calif3 = 0;
    }

    //parametros
    public Alumno(String matricula, String nombre, double c1, double c2, double c3){
        this.matricula = matricula;
        this.nombre = nombre;
        this.calif1 = c1;
        this.calif2 = c2;
        this.calif3 = c3;
    }

    //get
    public String getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public double getCalif1() { return calif1; }
    public double getCalif2() { return calif2; }
    public double getCalif3() { return calif3; }

    // promedio
    public double Promedio(){
        return (calif1 + calif2 + calif3)/3.0;
    }

    //
    public String resumen() {
        return matricula + "|" + nombre + "| Promedio: " + String.format("%.2f", Promedio());
    }
}
