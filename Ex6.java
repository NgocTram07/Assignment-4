
package Assignment_4;

import java.util.Scanner;
public class Ex6 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter average score: ");
        double score = Double.parseDouble(s.next());
        if(score>=9.0){
            System.out.println("Excellent");
        } else if(score>=8.0){
            System.out.println("Good");
        } else if(score>=6.5){
            System.out.println("Fair");
        } else if(score>=5.0){
            System.out.println("Average");
        } else{
            System.out.println("Fail");
        }
    }
}
