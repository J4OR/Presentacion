import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArbolInventario arbol = new ArbolInventario();
        Scanner scanner = new Scanner(System.in);

        arbol.insertar(1050, "Filtro de aceite",        "Bosch",     12);
        arbol.insertar(730,  "Pastillas de freno",      "Brembo",     8);
        arbol.insertar(1420, "Correa de distribución",  "Gates",      5);
        arbol.insertar(510,  "Bujía NGK",               "NGK",       20);
        arbol.insertar(890,  "Amortiguador delantero",  "Monroe",     3);
        arbol.insertar(1200, "Batería 60Ah",             "Exide",      4);
        arbol.insertar(640,  "Bomba de agua",            "Dayco",      6);
        arbol.insertar(1600, "Radiador aluminio",        "Valeo",      2);

        int opcion;
        do {
            System.out.println("\n--- CONTROL DE INVENTARIO (ALMACÉN DE REPUESTOS) ---");
            System.out.println("1. Ver inventario ordenado por código (InOrden)");
            System.out.println("2. Backup en PreOrden");
            System.out.println("3. Reporte de repuestos únicos (sin variantes)");
            System.out.println("4. Insertar nuevo repuesto");
            System.out.println("5. Buscar repuesto por código");
            System.out.println("6. Propiedades del árbol (altura y hojas)");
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
                    System.out.println();
                    arbol.backupPreOrden();
                    break;

                case 3:
                    arbol.reporteRepuestosUnicos();
                    break;

                case 4:
                    System.out.print("Código de referencia: ");
                    int codigo = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Descripción: ");
                    String descripcion = scanner.nextLine();
                    System.out.print("Marca: ");
                    String marca = scanner.nextLine();
                    System.out.print("Stock: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();
                    arbol.insertar(codigo, descripcion, marca, stock);
                    System.out.println("Repuesto insertado correctamente.");
                    break;

                case 5:
                    System.out.print("Código a buscar: ");
                    int codigoBuscar = scanner.nextInt();
                    scanner.nextLine();
                    Repuesto encontrado = arbol.buscar(codigoBuscar);
                    if (encontrado != null)
                        System.out.println("Repuesto encontrado: " + encontrado);
                    else
                        System.out.println("No se encontró ningún repuesto con código " + codigoBuscar + ".");
                    break;

                case 6:
                    System.out.println("Altura del árbol:  " + arbol.altura());
                    System.out.println("Nodos hoja:        " + arbol.contarHojas());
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
