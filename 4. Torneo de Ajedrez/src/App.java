// 4. Torneo de Ajedrez (Sistema de Rankings ELO)
// Una plataforma de ajedrez en línea gestiona el ranking ELO de sus jugadores en un BST. A medida que los jugadores completan partidas, su ELO se actualiza y se reinsertan en el árbol. El director del torneo necesita obtener la lista de jugadores que clasifican a la siguiente ronda, es decir, todos aquellos cuyo ELO se encuentre dentro de un rango específico.

// La Clase Jugador (Nodo): Debe contener elo (int, clave del BST), nombreUsuario (String), pais (String) y partidasJugadas (int).
// El Problema: Para la ronda de clasificación, el director fija un rango mínimo y máximo de ELO (por ejemplo, entre 1800 y 2200). Todos los jugadores en ese rango deben ser listados de menor a mayor ELO para armar los emparejamientos.
// Reto: Implementa el método listarEnRango(int eloMin, int eloMax) que recorra el árbol e imprima los datos de todos los jugadores cuyo elo esté dentro del rango [eloMin, eloMax] en orden ascendente. Usa la propiedad del BST para podar: si el nodo actual es menor que eloMin, solo explora el subárbol derecho; si es mayor que eloMax, solo explora el izquierdo.

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArbolTorneo arbol = new ArbolTorneo();
        Scanner scanner = new Scanner(System.in);

        arbol.insertar(2100, "MagnusFan99",   "Noruega",    342);
        arbol.insertar(1950, "ChessKing88",   "España",     210);
        arbol.insertar(2350, "GrandMasterX",  "Rusia",      580);
        arbol.insertar(1750, "PawnPusher",    "Colombia",   95);
        arbol.insertar(2050, "RookRuler",     "Argentina",  270);
        arbol.insertar(2500, "AlphaChess",    "EE.UU.",     710);
        arbol.insertar(1850, "KnightRider",   "México",     155);
        arbol.insertar(2200, "QueenSlayer",   "Francia",    430);

        int opcion;
        do {
            System.out.println("\n--- TORNEO DE AJEDREZ (SISTEMA DE RANKINGS ELO) ---");
            System.out.println("1. Ver todos los jugadores ordenados por ELO (InOrden)");
            System.out.println("2. Listar jugadores en rango de ELO");
            System.out.println("3. Insertar nuevo jugador");
            System.out.println("4. Buscar jugador por ELO");
            System.out.println("5. Propiedades del árbol (altura y hojas)");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println();
                    arbol.inOrden();
                    break;

                case 2:
                    System.out.print("ELO mínimo: ");
                    int eloMin = scanner.nextInt();
                    System.out.print("ELO máximo: ");
                    int eloMax = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println();
                    arbol.listarEnRango(eloMin, eloMax);
                    break;

                case 3:
                    System.out.print("ELO: ");
                    int elo = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nombre de usuario: ");
                    String nombreUsuario = scanner.nextLine();
                    System.out.print("País: ");
                    String pais = scanner.nextLine();
                    System.out.print("Partidas jugadas: ");
                    int partidas = scanner.nextInt();
                    scanner.nextLine();
                    arbol.insertar(elo, nombreUsuario, pais, partidas);
                    System.out.println("Jugador insertado correctamente.");
                    break;

                case 4:
                    System.out.print("ELO a buscar: ");
                    int eloBuscar = scanner.nextInt();
                    scanner.nextLine();
                    Jugador encontrado = arbol.buscar(eloBuscar);
                    if (encontrado != null)
                        System.out.println("Jugador encontrado: " + encontrado);
                    else
                        System.out.println("No se encontró ningún jugador con ELO " + eloBuscar + ".");
                    break;

                case 5:
                    System.out.println("Altura del árbol:  " + arbol.altura());
                    System.out.println("Nodos hoja:        " + arbol.contarHojas());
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
