import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;

        System.out.println("Enter a Number : ");
        int number = scanner.nextInt();

        System.out.println("Enter a Target Number you want to search in number : ");
        int targetnumber = scanner.nextInt();


        while (number > 0){
            int remainder = number %10;
            if (remainder == targetnumber){
                count++;
            }
            number = number/10;
        }
        System.out.println("the target number " + targetnumber + " comes " + count + " times");
        scanner.close();
    }
}