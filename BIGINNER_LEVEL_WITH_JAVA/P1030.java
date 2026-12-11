import java.util.Scanner;

public class P1030
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int NC = sc.nextInt();

        for (int i = 0; i < NC; i++)
        {
            int N = sc.nextInt();
            int K = sc.nextInt();
            int M = 0;

            for (int j = 2; j <= N; j++)
            {
                M = (M + K) % j;
            }

            System.out.println("Case " + (i + 1) + ": " + (M + 1));
        }

        sc.close();
    }
}
