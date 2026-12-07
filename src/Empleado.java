
public class Empleado {

    private String documento;
    private String nombre;
    private double sueldoMensual;
    private int edad;
    private String categoria;
    private double porcentajeAporte;
    private double aporteMensual;

    // Constructor
    public Empleado(String documento, String nombre, double sueldoMensual,
                    int edad, String categoria) {

        this.documento = documento;
        this.nombre = nombre;
        this.sueldoMensual = sueldoMensual;
        this.edad = edad;
        this.categoria = categoria;

        calcularAporte();
    }

    // Calcular aporte según la categoría

    public void calcularAporte() {

        switch (categoria) {

            case "Básica":
                porcentajeAporte = 0.02;
                break;

            case "Plata":
                porcentajeAporte = 0.04;
                break;

            case "Oro":
                porcentajeAporte = 0.06;
                break;

            case "Platino":
                porcentajeAporte = 0.08;
                break;
        }

        aporteMensual = sueldoMensual * porcentajeAporte;
    }

    // Métodos get

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSueldoMensual() {
        return sueldoMensual;
    }

    public int getEdad() {
        return edad;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getAporteMensual() {
        return aporteMensual;
    }

    // Mostrar información del empleado
    
    public String mostrarInformacion() {

        return "DOCUMENTO: " + documento +
                "\nNOMBRE: " + nombre +
                "\nSUELDO MENSUAL: $" + sueldoMensual +
                "\nEDAD: " + edad +
                "\nCATEGORÍA: " + categoria +
                "\nPORCENTAJE DE APORTE: " + (porcentajeAporte * 100) + "%" +
                "\nAPORTE MENSUAL: $" + aporteMensual +
                "\n--------------------------------";
    }
}
