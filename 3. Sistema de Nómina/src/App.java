// 3. Sistema de Nómina (Recursos Humanos)
// Una empresa de logística administra a sus empleados en un BST organizado por número de cédula. El área de RRHH consulta frecuentemente el empleado con el menor y el mayor número de cédula para procesar los extremos de la nómina. También necesita conocer la altura del árbol para auditar si la estructura sigue siendo eficiente después de muchas incorporaciones.

// La Clase Empleado (Nodo): Debe contener cedula (long, clave del BST), nombreCompleto (String), cargo (String) y salario (double).
// El Problema: El sistema debe poder ubicar al empleado con la cédula más baja (el más antiguo en el registro) y al de cédula más alta (el más reciente), y también reportar la altura actual del árbol para verificar que las búsquedas siguen siendo eficientes.
// Reto: Implementa buscarMinimo() y buscarMaximo(), que recorran el BST siguiendo siempre el subárbol izquierdo o derecho respectivamente hasta llegar a una hoja e impriman los datos del empleado encontrado. Implementa también reporteEficiencia() que imprima la altura actual del árbol y el número total de hojas (contarHojas()).


import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArbolNomina arbol = new ArbolNomina();
        Scanner scanner = new Scanner(System.in);

        arbol.insertar(10234567L, "Carlos Ramírez", "Conductor",        2800000.0);
        arbol.insertar(15678901L, "Ana Gómez",      "Coordinadora",     3500000.0);
        arbol.insertar(8901234L,  "Pedro Suárez",   "Auxiliar",         2200000.0);
        arbol.insertar(20345678L, "Laura Torres",   "Analista",         4100000.0);
        arbol.insertar(5678901L,  "Jorge Medina",   "Supervisor",       3800000.0);
        arbol.insertar(25012345L, "Sofía Herrera",  "Gerente de Zona",  6200000.0);
        arbol.insertar(12456789L, "Camilo Vargas",  "Despachador",      2600000.0);

        int opcion;
        do {
            System.out.println("\n--- SISTEMA DE NÓMINA (RECURSOS HUMANOS) ---");
            System.out.println("1. Ver empleados ordenados por cédula (InOrden)");
            System.out.println("2. Buscar empleado con cédula mínima");
            System.out.println("3. Buscar empleado con cédula máxima");
            System.out.println("4. Insertar nuevo empleado");
            System.out.println("5. Buscar empleado por cédula");
            System.out.println("6. Reporte de eficiencia del árbol");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println();
                    arbol.inOrden();
                    break;

                case 2:
                    arbol.buscarMinimo();
                    break;

                case 3:
                    arbol.buscarMaximo();
                    break;

                case 4:
                    System.out.print("Cédula: ");
                    long cedula = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Nombre completo: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();
                    System.out.print("Salario: ");
                    double salario = scanner.nextDouble();
                    scanner.nextLine();
                    arbol.insertar(cedula, nombre, cargo, salario);
                    System.out.println("Empleado insertado correctamente.");
                    break;

                case 5:
                    System.out.print("Cédula a buscar: ");
                    long cedulaBuscar = scanner.nextLong();
                    scanner.nextLine();
                    Empleado encontrado = arbol.buscar(cedulaBuscar);
                    if (encontrado != null)
                        System.out.println("Empleado encontrado: " + encontrado);
                    else
                        System.out.println("No se encontró ningún empleado con cédula " + cedulaBuscar + ".");
                    break;

                case 6:
                    arbol.reporteEficiencia();
                    break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 7);

        scanner.close();
    }
}
