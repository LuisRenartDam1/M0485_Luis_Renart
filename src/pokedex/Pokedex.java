/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pokedex;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lluis
 */
public class Pokedex {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        ArrayList<String> pokedex = new ArrayList<>();

        int opc;

        do {

            opc = menu();
            switch (opc) {
                case 1:
                    llenarPokedexAuto(pokedex);
                    break;
                case 2:
                    agregarPokemon(pokedex);
                    break;
                case 3:
                    agregarPokemonEnPosicion(pokedex);
                    break;
                case 4:
                    borrarPokemonPorNombre(pokedex);
                    break;
                case 5:
                    borrarPokemonPorPosicion(pokedex);
                    break;
                case 6:
                    buscarPokemon(pokedex);
                    break;
                case 7:
                    mostrarTodos(pokedex);
                    break;
                case 8:
                    obtenerPokemonEnPosicion(pokedex);
                    break;
                case 9:
                    contarPokemon(pokedex);
                    break;
                case 10:
                    hackPokedex(pokedex);
                    break;
                case 11:
                    borrarTodaPokedex(pokedex);
                    break;
            }
        } while (opc != 12);
    }

    public static int menu() {
        System.out.println("---------------------");
        System.out.println("1. Fill Pokedex auto");
        System.out.println("2. Add Pokemon");
        System.out.println("3. Add Pokemon at position");
        System.out.println("4. Delete Pokemon (por nombre)");
        System.out.println("5. Delete Pokemon at Position");
        System.out.println("6. Find Pokemon (por nombre)");
        System.out.println("7. Show All Pokemon");
        System.out.println("8. Get Pokemon at Position");
        System.out.println("9. Count Pokemon");
        System.out.println("10. Hack Pokedex");
        System.out.println("11. Erase Pokedex info");
        System.out.println("12. Exit");
        System.out.println("---------------------");

        Scanner sc = new Scanner(System.in);
        int opc = sc.nextInt();

        return opc;

    }

    public static void llenarPokedexAuto(ArrayList<String> pokedex) {

        pokedex.add("Greavard");
        pokedex.add("Dragonite");
        pokedex.add("Seel");
        pokedex.add("Charizard");
        pokedex.add("Eevee");

        System.out.println(pokedex);
        
    }

    public static void agregarPokemon(ArrayList<String> pokedex) {
        System.out.println("Nombre del pokemon que quieres añadir");
        Scanner sc = new Scanner(System.in);
        String nomPokemon = sc.nextLine();
        if (pokedex.contains(nomPokemon)) {
            System.err.println("Este pokemon ya esta en la pokedex");
        } else {
            pokedex.add(nomPokemon);
            System.out.println("Pokemon añadido");

        }
    }

    public static void agregarPokemonEnPosicion(ArrayList<String> pokedex) {
    
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una posicion:");
        int posicion = sc.nextInt();
        sc.nextLine();
 
        System.out.println("Introduce el nombre de pokemon:");
        String nombre = sc.nextLine();
 
        if (pokedex.contains(nombre.toUpperCase())) {
            System.out.println("El pokemon ya existe.");
        } else {
            while (pokedex.size() <= posicion - 1) {
                pokedex.add(null);
            }
            if (pokedex.get(posicion - 1) != null) {
                System.out.println("La posicion esta opcupado.");
            } else {
                pokedex.set(posicion - 1, nombre);
            }
        }
    }
    


    

    public static void borrarPokemonPorNombre(ArrayList<String> pokedex) {
        System.out.println("Nombre del pokemon que quieres eliminar");
        Scanner sc = new Scanner(System.in);
        String nomPokemon = sc.nextLine();
        if (pokedex.contains(nomPokemon)) {
            pokedex.remove(nomPokemon);
            System.out.println("Pokemon Eliminado");

        }

    }

    public static void borrarPokemonPorPosicion(ArrayList<String> pokedex) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Que posicion quieres borrar (0-1175)");
        int posicion = sc.nextInt();
        if (posicion >= 0 && posicion < pokedex.size()){
            pokedex.remove(posicion);
            System.out.println("Pokemon Eliminado");
        }else{
            System.err.println("El numero que has puesto no contiene ningun pokemon");

    }
    }

    public static void buscarPokemon(ArrayList<String> pokedex) {
        System.out.println("Nombre del pokemon que quieres buscar");
        Scanner sc = new Scanner(System.in);
        String nomPokemon = sc.nextLine();
        for (int i = 0; i < pokedex.size(); i++) {
            if (nomPokemon.equalsIgnoreCase(pokedex.get(i))) {
                System.out.println("El pokemon esta en la posicion " + i);
            }

        }

    }

    public static void mostrarTodos(ArrayList<String> pokedex) {
        for (int i = 0; i < pokedex.size(); i++) {
            System.out.println(i +"- "+ pokedex.get(i));
        }
        
    }

    public static void obtenerPokemonEnPosicion(ArrayList<String> pokedex) {
       Scanner sc = new Scanner(System.in);
        System.out.println("¿Que posición (0-1175) quieres saber?");
    int posicion = sc.nextInt();    

    if (posicion >= 0 && posicion < pokedex.size()) {
        System.out.println(pokedex.get(posicion));
    } else {
        System.err.println("El numero que has puesto no contiene ningun Pokemon");
    }
}
    

    public static void contarPokemon(ArrayList<String> pokedex) {
         int numeroDeElementos = pokedex.size();

        
        System.out.println("El número de elementos en la pokedex es: " + numeroDeElementos);

    }

    public static void hackPokedex(ArrayList<String> pokedex) {
       
            if (pokedex.size() < 100) {
            pokedex.clear();
            while (pokedex.size() < 100) {
                pokedex.add("Ditto");
            }
            System.out.println("Hecho.");
        } else {
            for (int i = 0 ; i < pokedex.size(); i++){
                pokedex.set(i, "Ditto");
                }
            System.out.println("Hecho.");
            }
        }
        
        


    public static void borrarTodaPokedex(ArrayList<String> pokedex) {
        pokedex.removeAll(pokedex);
        System.out.println("Pokedex borrada");

    }

}
