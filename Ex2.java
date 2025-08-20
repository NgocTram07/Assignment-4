
package Assignment_4;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args)
    {
        Scanner a = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = a.nextInt();
        if(age>=0 && age<=12){
            System.out.println("Child");
        } else if(age<=19){
            System.out.println("Teenager");
        } else if(age<=59){
            System.out.println("Adult");
        } else if(age>59){
            System.out.println("Senior");
        }
    }
}
