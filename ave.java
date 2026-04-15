import java.util.Scanner;

public class ave {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter 4 grades ");
    double g1 = input.nextDouble();
        double g2 = input.nextDouble();
            double g3 = input.nextDouble();
                double g4 = input.nextDouble();
      double sum = g1 + g2 + g3 + g4 ;
      double average= sum/4;
   System.out.print("average: " + average);
        input.close();
    }
}