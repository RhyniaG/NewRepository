
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author G10-GLUON
 * Name: Rhynia B. Galarretta
 * Section: Gluon
 * Date: September 11, 2025
 * Short desc: A program that takes performance scores for a team of warriors, calculates average, then assigns a performance
 * rating and bonus multiplier to each warrior based on their score relative to the average.
 */
public class GalarrettaScores {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner in = new Scanner(System.in);
        int count = 0; // number of valid scores entered
        double sum = 0;
        
        //Number of employees
        System.out.print("Enter the number of employees: " );//Input
        int numOfemployees = in.nextInt();
        
        int score[] = new int[numOfemployees];
        
        //Inputted score
        for (int i = 0; i < numOfemployees; i++) {
          int employeeNum = i + 1;
          System.out.print("Enter the score for employee" + employeeNum + ":" );//Input
          score[i] = in.nextInt();
        }
        
        System.out.println();
        
        //Average score
         for(double averageScore:score){
                     sum += averageScore;
        }
        double averageScore = sum / numOfemployees;
        System.out.println("The average score is: " + averageScore);//Output
 
        
        //Classification
        for (int i = 0; i < numOfemployees; i++) {
       int scores = score[i];
        String rate = "";
        
        if(scores > averageScore + 20 ){
             System.out.println("Employee " + (i+1) + " score is " + scores + " rated: Outstanding (1.5x Bonus)");
        } else if(scores > averageScore + 10){
             System.out.println("Employee " + (i+1) + " score is " + scores + " rated: Exceeds Expectation(1.2x Bonus)");
        } else if(scores >= averageScore - 10){
            System.out.println("Employee " + (i+1) + " score is " + scores + " rated: Meets Expectations(1.0x Bonus)");
        } else if(scores >= averageScore - 20){
             System.out.println("Employee " + (i+1) + " score is " + scores + " rated: Needs Improvement(0.8x Bonus)");
        }else{
             System.out.println("Employee " + (i+1) + " score is " + scores + " rated: Unsatisfactory(0.8x Bonus)");
        }
       
        
       
            
        
        
                  
}
}
}       

