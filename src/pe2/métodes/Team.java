/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe2.métodes;

import java.util.ArrayList;



/**
 *
 * @author iker
 */
class Team {
    
    private String name;
    private int points = 0;
    private final ArrayList<Player> players = new ArrayList<>(); //ya lo tenia echo

    public Team(String name) {
        this.name = name;          
    }
    
    public String getName(){
        return name;
    }
    
    public void score(Player player){
        
        int point= player.score();
        points += point;
        System.out.println(player.getName() + "anota "+ point + name + "lleva" + points);
    
    }
}
