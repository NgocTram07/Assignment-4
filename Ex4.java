
package Assignment_4;

import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args){
        Scanner a = new Scanner(System.in);
        System.out.print("Nhap a: ");
        int a1 = a.nextInt();
        Scanner b = new Scanner(System.in);
        System.out.print("Nhap b: ");
        int b1 = b.nextInt();
        Scanner t = new Scanner(System.in);
        System.out.print("Nhap toan tu (+,-,*,/): ");
        String t1 = t.next();
        if(t1.equals("/") && b1==0){ // dung .equals("") de ssanh chuoi, hoac dung .equalsIgnoreCase("") ss k phan biet hoa thuong
            System.out.println("Nhap sai");
        } else{
            switch(t1){
                case "+":System.out.println("a+b = " + (a1+b1)); break;
                case "-":System.out.println("a-b = " + (a1-b1)); break;
                case "*":System.out.println("a*b = " + (a1*b1)); break;
                case "/":System.out.println("a/b = " + (a1/b1)); break;
                default:System.out.println("Toan tu khong hop le");
            }
        }
    }
}
