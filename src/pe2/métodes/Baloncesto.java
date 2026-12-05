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

//    static ArrayList<String> names = new ArrayList<>();
//    static ArrayList<Integer> numbers = new ArrayList<>();
    static ArrayList<Player> players = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        boolean end = false;
        while (!end) {
            int option = menu();
            switch (option) {
                case 1:
//                    System.out.print("Give me the name: ");
//                    String playerName = scanner.nextLine();
//                    System.out.print("Give me the number: ");
//                    int playerNumber = scanner.nextInt();
//                    System.out.println("Give your age: ");
//                    int playerEdad = scanner.nextInt();
//                    
//                    Player player = new Player (playerName, playerNumber,playerEdad);
                    Player player1 = new Player("Carlos Martínez", 1, 28);
                    Player player2 = new Player("Javier López", 2, 24);
                    Player player3 = new Player("Miguel Torres", 4, 31);
                    Player player4 = new Player("Alejandro Ruiz", 5, 22);
                    Player player5 = new Player("Diego Fernández", 6, 26);
                    Player player6 = new Player("Sergio Navarro", 8, 29);
                    Player player7 = new Player("Pablo Romero", 9, 23);
                    Player player8 = new Player("Adrián Gil", 10, 27);
                    Player player9 = new Player("Hugo Sánchez", 11, 19);
                    Player player10 = new Player("Iván Moreno", 7, 33);
                    
                    System.out.println(player9.score());
                    
                    //eq1.addPlayer(player1);
                    addPlayer(player2);
                    addPlayer(player3);
                    addPlayer(player4);
                    addPlayer(player5);
                    addPlayer(player6);
                    addPlayer(player7);
                    addPlayer(player8);
                    addPlayer(player9);
                    addPlayer(player10);
                    
                    break;
                case 2:
                    showTeam();
                    break;
                case 3:
                    getScore();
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
        //        names.add(playerName);
        //        numbers.add(playerNumber);
        players.add(player);
    }

    private static void showTeam() {
//        for (int i = 0; i < names.size(); i++) {
//            System.out.println("name is" + names.get(i));
//            System.out.println("number is" + numbers.get(i));
//        }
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

    private static void getScore() {

    }
}
