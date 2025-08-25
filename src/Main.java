import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Animal tiger = new Tiger("Shiva");
        Animal dolphin = new Dolphin("Atlantic Humpback");
        Animal penguin = new Penguin("Glacier");

        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n=== Zoo Menu ===");
            System.out.println("1. Tiger");
            System.out.println("2. Dolphin");
            System.out.println("3. Penguin");
            System.out.println("4. Exit");
            System.out.print("Choose an animal: ");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    tiger.Introduction();
                    tiger.eat("meat");
                    tiger.digest();
                    ((Tiger) tiger).walk();
                    break;

                case 2:
                    dolphin.Introduction();
                    dolphin.eat("fish");
                    dolphin.digest();
                    ((Dolphin) dolphin).swim();
                    break;

                case 3:
                    penguin.Introduction();
                    penguin.eat("Small fishes");
                    penguin.digest();
                    ((Penguin) penguin).walk();
                    ((Penguin) penguin).swim();
                    break;

                case 4:
                    isRunning = false;
                    System.out.println("Existing zoo......bye!");
                    break;

                case 5:
                    System.out.println("Invalid choice , Please try again");
            }
        }
    }
}



