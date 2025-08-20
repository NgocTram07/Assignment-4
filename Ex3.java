
package Assignment_4;

import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args){
        Scanner y = new Scanner(System.in);
        System.out.print("Nhap nam: ");
        int year = y.nextInt();
        if(((year%4 == 0) && (year%100 != 0)) || year%400 ==0) {
            System.out.println("Nam " + year + " la nam nhuan");
        } else{
            System.out.println("Nam " + year + " khong phai la nam nhuan");
        }
    }
    
}
