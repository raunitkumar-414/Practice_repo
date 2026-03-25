import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t0 =0; int t1= 1;

        System.out.println("how many number do you want in Fibonacci series : ");
        int target = scanner.nextInt();

        System.out.println("Fibonacci Series is : ");
        System.out.println("1 = " + t0);
        System.out.println("2 = " + t1);

        for (int i=0; i<=target-3; i++){
            int next_term = t0+t1;
            System.out.println( i+3 + " = " + next_term );
            t0 =t1;
            t1 = next_term;


        }
        scanner.close();
    }
}