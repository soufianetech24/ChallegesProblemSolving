
import java.util.Scanner;

public class ChallengeRobot {
    public static void main(String[] args) {
        int x = 0;
        int y = 0;
        System.out.println("1) UP");
        System.out.println("2) DOWN");
        System.out.println("3) RIGHT");
        System.out.println("4) LEFT");
        System.out.println("0) Stop and view the finale position: ");

        int choice;
        do {
            Scanner scanner = new Scanner(System.in);
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    y++;
                    System.out.println("The robot has successfully go up .");
                    break;
                case 2:
                    y--;
                    System.out.println("The robot has successfully go down .");
                    break;
                case 3:
                    x++;
                    System.out.println("The robot has successfully go right .");
                    break;
                case 4:
                    x--;
                    System.out.println("The robot has successfully go left .");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("invalid output !!!");
                    break;

            }
        } while (choice != 0);

        System.out.println("finale position: (" + x + "," + y + ")");
        if (x == 0 && y == 0) {
            System.out.println("Le robot est revenu au point de dÃ©part");
        }

    }
}