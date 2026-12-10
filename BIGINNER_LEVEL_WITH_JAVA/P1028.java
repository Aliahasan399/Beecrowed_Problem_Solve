import java.util.Scanner;

public class P1028
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        for (int i = 0; i < N; i++)
        {
            int F1 = sc.nextInt();
            int F2 = sc.nextInt();

            System.out.println(gcd(F1, F2));
        }

        sc.close();
    }

    static int gcd(int A, int B)
    {
        if (B == 0)
        {
            return A;
        }
        return gcd(B, A % B);
    }
}
