import java.util.Scanner;

public class P1051
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        double salary = sc.nextDouble();
        double tax;

        if (salary <= 2000)
        {
            System.out.println("Isento");
        }
        else if (salary <= 3000)
        {
            tax = (salary - 2000) * 0.08;
            System.out.printf("R$ %.2f\n", tax);
        }
        else if (salary <= 4500)
        {
            tax = 1000 * 0.08 + (salary - 3000) * 0.18;
            System.out.printf("R$ %.2f\n", tax);
        }
        else
        {
            tax = 1000 * 0.08 + 1500 * 0.18 + (salary - 4500) * 0.28;
            System.out.printf("R$ %.2f\n", tax);
        }

        sc.close();
    }
}
