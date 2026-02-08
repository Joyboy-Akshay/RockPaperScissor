package com.codegnan.program;

import com.codegnan.rockpaperscissor.RockPaperScissor;
import java.util.Scanner;


class MainProgram{
    public static void main(String[] args){
        RockPaperScissor obj = new RockPaperScissor();
        int scoreHuman = 0;
        int scoreSystem=0;
        //display game
        
        Scanner sc = new Scanner(System.in);
        
        while(true){
            System.out.println("     === Rock-Paper-Scissors ===\n     1. Play Game\n     2. View Score\n     3. Exit");
            System.out.println("Enter your choice");
            int num = sc.nextInt();
            
            if(num==1){
                char randMach = obj.computerGeneration();
                char humanIn = obj.humanInput();
                
                if(humanIn==randMach){
                    System.out.println("Draw!");
                    System.out.println("Score :  \n"+"player score : "+scoreHuman+"\n"+"computer score :"+scoreSystem );
                    System.out.println("Enter input again");
                    
                }else if(humanIn=='R' && randMach=='S' || humanIn=='S' && randMach=='P' || humanIn=='P' && randMach=='R'){
                    System.out.println("players wins!");
                    scoreHuman++;
                    System.out.println("Score :  \n"+"player score : "+scoreHuman+"\n"+"computer score :"+scoreSystem );
                    System.out.println("Enter input again");

                }else{
                    System.out.println("computer wins!");
                    scoreSystem++;
                    System.out.println("Score :  \n"+"player score : "+scoreHuman+"\n"+"computer score :"+scoreSystem );
                    System.out.println("Enter input again");
                    
                }
            }else if(num==2){
                System.out.println("Score :  \n"+"player score : "+scoreHuman+"\n"+"computer score :"+scoreSystem );
                System.out.println("Enter input again");
                
            }else if (num == 3) {

                System.out.println("Exiting Game...");
                break;   

            } 
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }
        
    }
}