import java.util.Scanner;

public class P1065
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int X;
        int count = 0;

        for (int i = 0; i < 5; i++)
        {
            X = sc.nextInt();

            if (X % 2 == 0)
            {
                count++;
            }
        }

        System.out.println(count + " valores pares");

        sc.close();
    }
}
