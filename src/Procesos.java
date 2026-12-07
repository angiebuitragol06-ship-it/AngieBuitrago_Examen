
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class Procesos {

    private ArrayList<Empleado> empleados;

    // Constructor

    public Procesos() {

        empleados = new ArrayList<>();

        menu();
    }

    // Menu  ::)))
    public void menu() {

        int opcion = 0;

        do {

            String menu = "========== SISTEMA DE APORTES ==========\n\n" +
                          "1. Registrar empleados\n" +
                          "2. Listar todos los empleados\n" +
                          "3. Buscar empleado por documento\n" +
                          "4. Calcular promedio de aportes\n" +
                          "5. Contar empleados mayores de 60 años\n" +
                          "6. Contar empleados menores de 30 años\n" +
                          "7. Salir\n\n" +
                          " Seleccione una opción:";

            String dato = JOptionPane.showInputDialog(null, menu, "Menú principal", JOptionPane.QUESTION_MESSAGE);

            if (dato == null) {
                opcion = 7;
            } else {

                try {
                    opcion = Integer.parseInt(dato);

                    switch (opcion) {

                        case 1:
                            registrarEmpleados();
                            break;

                        case 2:
                            listarEmpleados();
                            break;

                        case 3:
                            buscarEmpleado();
                            break;

                        case 4:
                            calcularPromedioAportes();
                            break;

                        case 5:
                            contarMayoresDe60();
                            break;

                        case 6:
                            contarMenoresDe30();
                            break;

                        case 7:
                            JOptionPane.showMessageDialog(null,
                                    "Programa finalizado.");
                            break;

                        default:
                            JOptionPane.showMessageDialog(null,
                                    "Opción no válida.");
                    }

                } catch (NumberFormatException e) {

                    JOptionPane.showMessageDialog(null,
                            "Debe ingresar un número.");
                }
            }

        } while (opcion != 7);
    }

    // Registrar empleados

    public void registrarEmpleados() {

        int respuesta = JOptionPane.YES_OPTION;

        do {

            String documento = JOptionPane.showInputDialog(
                    "Ingrese el documento del empleado:"
            );

            if (documento == null) {
                return;
            }

            documento = documento.trim();

            if (documento.isEmpty()) {
                JOptionPane.showMessageDialog(null,
                        "El documento no puede estar vacío.");
                continue;
            }

            if (buscarPorDocumento(documento) != null) {

                JOptionPane.showMessageDialog(null,
                        "Ya existe un empleado con ese documento.");

            } else {

                String nombre = JOptionPane.showInputDialog(
                        "Ingrese el nombre del empleado:"
                );

                if (nombre == null) {
                    return;
                }

                nombre = nombre.trim();

                if (nombre.isEmpty()) {JOptionPane.showMessageDialog(null, "El nombre no puede estar vacío.");
                    continue;
                }

                Double sueldo = leerSueldo();

                if (sueldo == null) {
                    return;
                }

                Integer edad = leerEdad();

                if (edad == null) {
                    return;
                }

                String[] categorias = {
                        "Básica", "Plata", "Oro", "Platino"
                };

                String categoria = (String) JOptionPane.showInputDialog(null, "Seleccione la categoría de afiliación:", "Categoría", JOptionPane.QUESTION_MESSAGE, null, categorias, categorias[0]);

                if (categoria == null) {
                    return;
                }

                Empleado empleado = new Empleado(
                        documento, nombre, sueldo, edad, categoria
                );

                empleados.add(empleado);

                JOptionPane.showMessageDialog(null, "Empleado registrado correctamente.\n\n" + empleado.mostrarInformacion());
            }

            respuesta = JOptionPane.showConfirmDialog(null, "¿Desea registrar otro empleado?", "Continuar registro", JOptionPane.YES_NO_OPTION);

        } while (respuesta == JOptionPane.YES_OPTION);
    }

    // Leer sueldo
    private Double leerSueldo() {

        while (true) {

            String dato = JOptionPane.showInputDialog(
                    "Ingrese el sueldo mensual:"
            );

            if (dato == null) {
                return null;
            }

            try {

                double sueldo = Double.parseDouble(
                        dato.replace(",", ".")
                );

                if (sueldo > 0) {
                    return sueldo;
                }

                JOptionPane.showMessageDialog(null,
                        "El sueldo debe ser mayor que cero.");

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(null,
                        "Ingrese un sueldo válido.");
            }
        }
    }

    // Leer edad
    private Integer leerEdad() {

        while (true) {

            String dato = JOptionPane.showInputDialog(
                    "Ingrese la edad del empleado:"
            );

            if (dato == null) {
                return null;
            }

            try {

                int edad = Integer.parseInt(dato);

                if (edad >= 0) {
                    return edad;
                }

                JOptionPane.showMessageDialog(null,
                        "La edad no puede ser negativa.");

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(null,
                        "Ingrese una edad válida.");
            }
        }
    }

    // Buscar empleado por documento
    private Empleado buscarPorDocumento(String documento) {

        for (Empleado empleado : empleados) {

            if (empleado.getDocumento().equals(documento)) {

                return empleado;
            }
        }

        return null;
    }

    // Consultar empleado
    public void buscarEmpleado() {

        String documento = JOptionPane.showInputDialog(
                "Ingrese el documento que desea buscar:"
        );

        if (documento == null) {
            return;
        }

        Empleado empleado = buscarPorDocumento(documento.trim());

        if (empleado != null) {

            JOptionPane.showMessageDialog(
                    null,
                    empleado.mostrarInformacion(),
                    "Información del empleado",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            JOptionPane.showMessageDialog(null,
                    "Empleado no encontrado.");
        }
    }

    // Listar todos los empleados
    public void listarEmpleados() {

        if (empleados.isEmpty()) {

            JOptionPane.showMessageDialog(null,
                    "No hay empleados registrados.");

            return;
        }

        String informacion = "===== LISTADO DE EMPLEADOS =====\n\n";

        for (Empleado empleado : empleados) {

            informacion += empleado.mostrarInformacion() + "\n";
        }

        JOptionPane.showMessageDialog(null, informacion, "Empleados registrados", JOptionPane.INFORMATION_MESSAGE);
    }

    // Calcular promedio de aportes
    public void calcularPromedioAportes() {

        if (empleados.isEmpty()) {

            JOptionPane.showMessageDialog(null, "No hay empleados registrados.");

            return;
        }

        double sumaAportes = 0;

        for (Empleado empleado : empleados) {

            sumaAportes += empleado.getAporteMensual();
        }

        double promedio = sumaAportes / empleados.size();

        JOptionPane.showMessageDialog(
                null,
                "PROMEDIO DE APORTES\n\n" +
                        "Total de empleados: " + empleados.size() +
                        "\nSuma de aportes: $" + sumaAportes +
                        "\nPromedio: $" + promedio
        );
    }

    // Contar empleados mayores de 60 años
    public void contarMayoresDe60() {

        int contador = 0;

        for (Empleado empleado : empleados) {

            if (empleado.getEdad() > 60) {

                contador++;
            }
        }

        JOptionPane.showMessageDialog(null, "Cantidad de empleados mayores de 60 años: " + contador);
    }


    // Contar empleados menores de 30 años
    public void contarMenoresDe30() {

        int contador = 0;

        for (Empleado empleado : empleados) {

            if (empleado.getEdad() < 30) {

                contador++;
            }
        }

        JOptionPane.showMessageDialog(null, "Cantidad de empleados menores de 30 años: " + contador
        );
    }
}
