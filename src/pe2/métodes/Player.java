/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
* Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe2.métodes;

import java.util.Random;

/**
 *
 * @author JoseAlbertoPortugalO
 */
class Player {

    private String name;
    private int number;
    private int edad;
    private int points;

    public Player(String name, int number, int edad) {
        this.name = name;
        this.number = number;
        this.edad = edad;

    }

    public int getEdad() {
        return edad;
    }

    public int score() {
        Random random = new Random(); 
        int randomScore = random.nextInt(0, 4);    
        points += randomScore ;
        return randomScore;

    }
    public int getPoints(){
        return points;
    }

    @Override
    public String toString() {
        return "Player{" + "name=" + name + ", number=" + number + ", edad=" + edad + '}';
    }

    public void bounce() {
        System.out.println("player is bouncing");

    }

   

    void jump(int height) {
        System.out.println("player is jumping" + height);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        if (number <= 0) {
            System.out.println("number is wrong");
            this.number = 0;

        } else {
            this.number = number;

        }
    }

}
