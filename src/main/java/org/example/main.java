package org.example;

import java.util.Scanner;

public class main {


    public static final String NOMBRE = "Eliminar nombre: ";

    public static void main(String[] args) {

        cumpleRepo repo = new cumpleRepo();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println(Constantes.MENU_TITULO);
            System.out.println(Constantes.MENU_LISTAR);
            System.out.println(Constantes.MENU_BUSCAR_DIA);
            System.out.println(Constantes.MENU_BUSCAR_NOMBRE);
            System.out.println(Constantes.MENU_ANHADIR);
            System.out.println(Constantes.MENU_ELIMINAR);
            System.out.println(Constantes.MENU_SALIR);

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    for (cumpleAgenda c : repo.GetLista()) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "2":
                    System.out.print(Constantes.DIA);
                    int dia = Integer.parseInt(sc.nextLine());
                    for (cumpleAgenda c : repo.BuscarPorDia(dia)) {
                        System.out.println(c.GetNombre());
                    }
                    break;

                case "3":
                    System.out.print(Constantes.NOMBRE);
                    cumpleAgenda c = repo.BuscarPorNombre(sc.nextLine());
                    if (c != null) System.out.println(c.GetNombre());
                    break;

                case "4":
                    System.out.print(Constantes.NOMBRE);
                    String nombre = sc.nextLine();
                    System.out.print(Constantes.DIA);
                    int d = Integer.parseInt(sc.nextLine());
                    System.out.print("Mes: ");
                    int m = Integer.parseInt(sc.nextLine());
                    repo.AddCumple(new cumpleAgenda(nombre, d, m));
                    break;

                case "5":
                    System.out.print(NOMBRE);
                    repo.EliminarPorNombre(sc.nextLine());
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
