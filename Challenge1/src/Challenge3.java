import java.util.Random;
import java.util.Scanner;

public class Challenge3{
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int x = random.nextInt(10)+1;

        while(true){

            System.out.print("Devinez le nombre (1-10) :");
            int number = scanner.nextInt();
            if(number>x){
                System.out.println("Woah! C'est un grand nombre, devine encore une fois.");
            } else if (number<x) {
                System.out.println("Trop petit ! Essayez encore.");
            }else {
                System.out.println("Bravo ! Vous avez trouvé.");break;
            }

        }
        scanner.close();
    }
}

