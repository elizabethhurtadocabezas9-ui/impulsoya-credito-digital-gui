package logica;

public class GestorCreditos {
    public static final double LIMITE_APROBACION_COP = 3_000_000.0;
    public static final int CAPACIDAD_MAXIMA = 100;

    // 4 vectores paralelos alineados por el mismo índice (RF-06 / RD-03)
    private final String[] nombres = new String[CAPACIDAD_MAXIMA];
    private final String[] fechasNacimiento = new String[CAPACIDAD_MAXIMA];
    private final String[] profesiones = new String[CAPACIDAD_MAXIMA];
    private final double[] promediosSalariales = new double[CAPACIDAD_MAXIMA];
    private int totalRegistros = 0;

    public boolean validarCredenciales(String usuario, String contrasena) {
        return "Admin1".equals(usuario) && "Empresa1".equals(contrasena);
    }

    public double calcularPromedio(double s1, double s2, double s3) {
        return (s1 + s2 + s3) / 3.0;
    }

    public boolean evaluarAprobacion(double promedio) {
        return promedio > LIMITE_APROBACION_COP;
    }

    public boolean registrarEnVectores(String nombre, String fechaNac, String profesion, double promedio) {
        if (totalRegistros >= CAPACIDAD_MAXIMA) {
            return false;
        }
        nombres[totalRegistros] = nombre;
        fechasNacimiento[totalRegistros] = fechaNac;
        profesiones[totalRegistros] = profesion;
        promediosSalariales[totalRegistros] = promedio;
        totalRegistros++;
        return true;
    }

    public int getTotalRegistros() { return totalRegistros; }
    public String getNombre(int i) { return nombres[i]; }
    public String getFechaNacimiento(int i) { return fechasNacimiento[i]; }
    public String getProfesion(int i) { return profesiones[i]; }
    public double getPromedioSalarial(int i) { return promediosSalariales[i]; }
}
