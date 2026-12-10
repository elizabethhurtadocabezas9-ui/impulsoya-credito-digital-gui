package modelo;

public class SolicitudCredito {
    private String primerNombre;
    private String fechaNacimiento;
    private String profesion;
    private double salario1;
    private double salario2;
    private double salario3;
    private double promedioSalarial;
    private boolean aprobado;

    public SolicitudCredito(String primerNombre, String fechaNacimiento, String profesion,
                            double salario1, double salario2, double salario3,
                            double promedioSalarial, boolean aprobado) {
        this.primerNombre = primerNombre;
        this.fechaNacimiento = fechaNacimiento;
        this.profesion = profesion;
        this.salario1 = salario1;
        this.salario2 = salario2;
        this.salario3 = salario3;
        this.promedioSalarial = promedioSalarial;
        this.aprobado = aprobado;
    }

    public String getPrimerNombre() { return primerNombre; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public String getProfesion() { return profesion; }
    public double getSalario1() { return salario1; }
    public double getSalario2() { return salario2; }
    public double getSalario3() { return salario3; }
    public double getPromedioSalarial() { return promedioSalarial; }
    public boolean isAprobado() { return aprobado; }
}
