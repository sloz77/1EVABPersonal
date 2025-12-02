package org.example;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        cumpleRepo repo = new cumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            pintarMenu();

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    listar(repo);
                    break;

                case "2":
                    buscarPorDia(sc, repo);
                    break;

                case "3":
                    buscarPorNombre(repo, sc);
                    break;

                case "4":
                    anhadir(sc, repo);
                    break;

                case "5":
                    eliminar(repo, sc);
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }

    private static void eliminar(cumpleRepo repo, Scanner sc) {
        System.out.print("Eliminar nombre: ");
        repo.EliminarPorNombre(sc.nextLine());
    }

    private static void anhadir(Scanner sc, cumpleRepo repo) {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Día: ");
        int d = Integer.parseInt(sc.nextLine());
        System.out.print("Mes: ");
        int m = Integer.parseInt(sc.nextLine());
        repo.AddCumple(new cumpleAgenda(nombre, d, m));
    }

    private static void buscarPorNombre(cumpleRepo repo, Scanner sc) {
        System.out.print("Nombre: ");
        cumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
        if (c != null) System.out.println(c.GetNombre());
    }

    private static void buscarPorDia(Scanner sc, cumpleRepo repo) {
        System.out.print("Día: ");
        int dia = Integer.parseInt(sc.nextLine());
        for (cumpleAgenda c : repo.BuscarPorDia(dia)) {
            System.out.println(c.GetNombre());
        }
    }

    private static void listar(cumpleRepo repo) {
        for (cumpleAgenda c : repo.GetLista()) {
            System.out.println(c.GetNombre());
        }
    }

    private static void pintarMenu() {
        System.out.println("\n=== AGENDA ===");
        System.out.println("1. Listar");
        System.out.println("2. Buscar por día");
        System.out.println("3. Buscar por nombre");
        System.out.println("4. Añadir");
        System.out.println("5. Eliminar");
        System.out.println("6. Salir");
    }
}
