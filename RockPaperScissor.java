package com.codegnan.rockpaperscissor;

import java.util.Scanner;
public class RockPaperScissor{
    
    
    public char computerGeneration(){
         

        //system choice generating by random method
         int choice = 1+(int)(Math.random()*3);
        //System.out.println(choice);

        if(choice==1){
            
            return 'R';
        }else if(choice==2){
           
            return 'P';
        }else{
            return 'S';
        }
        
        

    }
    public char humanInput(){
        Scanner sc = new Scanner(System.in);
        char input = sc.next().charAt(0);
        while(true){
            switch (input) {
                case 'r':
                case 'R':
                    
                    return 'R';
                case 'p':
                case 'P':
                    
                    return 'P';
                case 's':
                case 'S':
                    
                    return 'S';
                default:
                    System.out.println("invalid input! try again");
                    break;
            }
            
        }
    }

    
}   