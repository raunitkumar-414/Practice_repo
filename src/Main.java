import java.util.Scanner;

public class Main {
    public static void main (String [] args){

        Scanner scanner = new Scanner(System.in);

        Car car1 = new Car("Toyota", "Red", 1500000);
        Car car2 = new Car("Thar", "Black", 2000000);

        System.out.println(car1.brand + " " + car1.colour + " " + car1.price);
        System.out.println(car2.brand + " " + car2.colour + " " + car2.price);

        System.out.print("Do you start car1's engine or car's 2, 1 for car's 1 & 2 for car's 2 : ");
        int choice = scanner.nextInt();

        if (choice == 1){
            System.out.println("car1");
            car1.engineStarts();
        }
        else if (choice == 2) {
            System.out.println("car2");
            car2.engineStarts();}
        else{
            System.out.println("invalid choice");
        }

    }
}