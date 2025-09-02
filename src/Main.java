import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /*
        Scanner sc = new Scanner(System.in);
        System.out.println("Escriba la cantidad de numeros: ");
        int num = sc.nextInt();
        for (int j = 0 ; j <= num; j++) {
            for (int num2 = num; num2 <= 40; num2++) ;
            {
                System.out.println("Escribe el numero que desea: ");
                int i = sc.nextInt();
                if (i == 1) {
                    System.out.println("1");
                }
                if (i == 2) {
                    System.out.println("2");
                }
                if (i == 3) {
                    System.out.println("6");
                }
                if (i == 4) {
                    System.out.println("4");
                } else if (i >= 5) {
                    System.out.println("0");
                }
         }

         m,.-
         */
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite los numeros: ");
        int n = sc.nextInt();
        int j = sc.nextInt();
        int i = sc.nextInt();
        int suma;
        suma = n+j+i;
        System.out.println(n + " + " + j + " + " + i + " = " +suma);
    }
    }
