import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main (String[] args) throws InterruptedException {
//  for loop = execute some code a certain amount of times
    int start = 20;
        for (int i = start; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000);

        }
        System.out.println("HAPPY NEW YEAR!");
  }
}
