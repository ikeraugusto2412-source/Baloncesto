/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pe2.métodes;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author JoseAlbertoPortugalO
 */
public class Baloncesto {

    // static ArrayList<String> names = new ArrayList<>();
    // static ArrayList<Integer> numbers = new ArrayList<>();
    static ArrayList<Player> players = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static Team equipo1 = new Team("Equipo 1");
    static Team equipo2 = new Team("Equipo 2");

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        boolean end = false;
        while (!end) {
            int option = menu();
            switch (option) {
                case 1:
                    // System.out.print("Give me the name: ");
                    // String playerName = scanner.nextLine();
                    // System.out.print("Give me the number: ");
                    // int playerNumber = scanner.nextInt();
                    // System.out.println("Give your age: ");
                    // int playerEdad = scanner.nextInt();
                    //
                    // Player player = new Player (playerName, playerNumber,playerEdad);
                    Player prueba = new Player("Test", 99, 20);
                    System.out.println("tirada 1: " + prueba.score());
                    System.out.println("tirada 2: " + prueba.score());
                    System.out.println("total: " + prueba.getPoints());
                    break;
                case 2:
                    showTeam();
                    break;
                case 5:
                    end = true;
                    break;
                default:
                    System.out.println("Invalid option!");
                    break;
            }
        }
    }

    private static void addPlayer(Player player) {
        // names.add(playerName);
        // numbers.add(playerNumber);
        players.add(player);
    }

    private static void showTeam() {
        // for (int i = 0; i < names.size(); i++) {
        // System.out.println("name is" + names.get(i));
        // System.out.println("number is" + numbers.get(i));
        // }
        for (Player player : players) {
            System.out.println("data" + player);
        }
    }

    public static int menu() {
        System.out.println("--- Basket team ---");
        System.out.println("1. Add player");
        System.out.println("2. Show team");
        System.out.println("5. Exit");
        System.out.println("-------------------");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine();
        return option;
    }

    private static void autoTeam() {
        return;
    }
}
