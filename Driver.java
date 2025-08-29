import java.util.Scanner;

public class Driver {
    public static void main(String[] args){
        String make = "";
        String model = "";
        int year = 0;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the make of your car");
        System.out.print("Enter: ");
        make = input.nextLine();
        System.out.println("Enter the model of your car");
        System.out.print("Enter: ");
        model = input.nextLine();
        System.out.println("Enter the year of your car");
        System.out.print("Enter: ");
        year = input.nextInt();


        Car userCar = new Car(make, model, year);
        System.out.println(userCar.printInfo());
    }
}
