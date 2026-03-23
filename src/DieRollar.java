import java.util.Scanner;
import java.util.Random;
public class DieRollar {
    void main() {

        Scanner in = new Scanner(System.in);
        Random gen = new Random();
        int val = gen.nextInt(6) + 1;
        int valTwo = gen.nextInt(6) + 1;
        int valThree = gen.nextInt(6) + 1;
        int sum = (val + valTwo + valThree);
        int rollCount = 1;
        String repeat ="Y";
        boolean done = false;


        System.out.printf("Roll Die1 Die2 Die3 Sum");
        System.out.println("");
        System.out.printf("------------------------");
        System.out.println("");

        do
        {
             done = false;

             while (!done)
             {

                 val = gen.nextInt(6) + 1;
                 valTwo = gen.nextInt(6) + 1;
                 valThree = gen.nextInt(6) +1;
                 sum = (val + valTwo + valThree);

                 System.out.printf(rollCount + "     " + val + "    " + valTwo + "     " + valThree + "     " + sum);
                 System.out.println("");
                 rollCount++;

                 if (val == valTwo && val == valThree)
                 {
                     done = true;
                     System.out.println("You got a Triple!");
                 }
             }
                     System.out.println("Do you want to play again? [Y/N]: ");
                     repeat = in.nextLine();

        } while(repeat.equalsIgnoreCase("Y"));
    }
}




