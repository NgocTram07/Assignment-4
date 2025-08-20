package Assignment_4;

import java.util.Scanner;

public class Ex1 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("Nhap so nguyen n: ");
        int n1 = n.nextInt();
        if((n1 % 2) == 0) {
            System.out.println(n1 + " la so chan");
        } else {
            System.out.println(n1 + " la so le");
        }
    }

}
