import java.util.Random;
import java.util.Scanner;

public class GuessNumber{
    public static void main(String[] args) throws Exception {

        Scanner cin = new Scanner(System.in);
        Random random = new Random();

        int targetNumber = random.nextInt(0,99) + 1;
        int trying = 5;
        boolean gussed = false;

        while (!(gussed || trying == 0)) {

            System.out.print("Guss The Truth Number between 1-100 : ");
            int number = cin.nextInt();

            if(number > targetNumber){
                --trying;

                if(trying > 0){
                System.out.println("The number is too high!\n" + "You have: " + trying);
                }
            }else if (number == targetNumber){
                System.out.println("WOW, Win !");
                gussed = true;

            }else if (number < targetNumber){
                --trying;

                if(trying > 0){
                System.out.println("Try Again, The number is too low!\n " + "You have: " + trying);
                }
            }

        }   if (trying == 0) {
            System.out.println("Game Over !"); 
            System.out.println("The Truth Number Is : " + targetNumber);
        }
    }
}
