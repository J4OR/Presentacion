// 2. Catálogo Digital (Biblioteca Universitaria)
// La biblioteca de la universidad organiza su colección de libros en un BST usando el ISBN como clave única. Cada vez que ingresa un libro nuevo, se inserta automáticamente en el árbol. El sistema debe poder confirmar si un ISBN ya existe antes de registrar un nuevo ejemplar y listar toda la colección ordenada por ISBN.

// La Clase Libro (Nodo): Debe contener isbn (long, clave del BST), titulo (String), autor (String) y anioPublicacion (int).
// El Problema: Al final del semestre, el bibliotecario necesita imprimir el inventario completo ordenado de menor a mayor por ISBN para enviarlo a la sede central. También debe verificar si un ISBN específico ya existe en el catálogo antes de registrar una donación.
// Reto: Implementa el método imprimirCatalogo() usando el recorrido InOrden para listar todos los libros en orden ascendente de ISBN (imprime isbn - titulo - autor). Además, implementa existeISBN(long isbn) que retorne true si el libro ya está registrado y false en caso contrario.

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArbolCatalogo arbol = new ArbolCatalogo();
        Scanner scanner = new Scanner(System.in);

        arbol.insertar(9780131101630L, "The C Programming Language", "Kernighan & Ritchie", 1988);
        arbol.insertar(9780201633610L, "Design Patterns", "Gang of Four", 1994);
        arbol.insertar(9780132350884L, "Clean Code", "Robert C. Martin", 2008);
        arbol.insertar(9780596517748L, "JavaScript: The Good Parts", "Douglas Crockford", 2008);
        arbol.insertar(9780135957059L, "The Pragmatic Programmer", "Hunt & Thomas", 2019);
        arbol.insertar(9780201485677L, "The Mythical Man-Month", "Frederick Brooks", 1995);
        arbol.insertar(9780262033848L, "Introduction to Algorithms", "CLRS", 2009);

        int opcion;
        do {
            System.out.println("\n--- CATÁLOGO DIGITAL (BIBLIOTECA UNIVERSITARIA) ---");
            System.out.println("1. Imprimir catálogo ordenado por ISBN");
            System.out.println("2. Verificar si existe un ISBN");
            System.out.println("3. Insertar nuevo libro");
            System.out.println("4. Buscar libro por ISBN");
            System.out.println("5. Propiedades del árbol (altura y hojas)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println();
                    arbol.imprimirCatalogo();
                    break;

                case 2:
                    System.out.print("ISBN a verificar: ");
                    long isbnVerificar = scanner.nextLong();
                    scanner.nextLine();
                    if (arbol.existeISBN(isbnVerificar))
                        System.out.println("El ISBN " + isbnVerificar + " YA existe en el catálogo.");
                    else
                        System.out.println("El ISBN " + isbnVerificar + " NO existe. Puede registrarse.");
                    break;

                case 3:
                    System.out.print("ISBN: ");
                    long isbn = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("Año de publicación: ");
                    int anio = scanner.nextInt();
                    scanner.nextLine();
                    arbol.insertar(isbn, titulo, autor, anio);
                    System.out.println("Libro insertado correctamente.");
                    break;

                case 4:
                    System.out.print("ISBN a buscar: ");
                    long isbnBuscar = scanner.nextLong();
                    scanner.nextLine();
                    Libro encontrado = arbol.buscar(isbnBuscar);
                    if (encontrado != null)
                        System.out.println("Libro encontrado: " + encontrado);
                    else
                        System.out.println("No se encontró ningún libro con ISBN " + isbnBuscar + ".");
                    break;

                case 5:
                    System.out.println("Altura del árbol:" + arbol.altura());
                    System.out.println("Nodos hoja:" + arbol.contarHojas());
                    break;

                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}
