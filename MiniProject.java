
import java.util.Scanner;

public class MiniProject {
    public static void main(String[] args) {
        // Mini-Project
        Scanner sc =new Scanner(System.in);
        int MyNumber= (int)(Math.random()*100);
        int userNumber=0;
        int attempts = 0;
        do { 
            System.out.println("Guess My Number:");
            userNumber=sc.nextInt();
              if (userNumber < 1 || userNumber > 100) {
            System.out.println("Invalid input! Enter a number between 1 and 100.");
            continue;
        }

        attempts++;
            
            if (MyNumber==userNumber) {
                System.out.println("Bingo! you got it. " + attempts + " attempts");
                break;
            }
            else if (userNumber>MyNumber) {
                System.out.println("your number is too large");
            }
            else{
                System.out.println("your number is too small");
            }
        } while (userNumber>=0);
        System.out.print("MyNumber was:");
        System.out.println(MyNumber);
    }
}
