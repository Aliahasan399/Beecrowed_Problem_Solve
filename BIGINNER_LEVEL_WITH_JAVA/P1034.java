import java.util.Scanner;

public class P1034
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 0; t < T; t++)
        {
            int N = sc.nextInt();
            int M = sc.nextInt();
            int[] a = new int[N];

            for (int i = 0; i < N; i++)
            {
                a[i] = sc.nextInt();
            }

            int[] dp = new int[M + 1];

            for (int i = 1; i <= M; i++)
            {
                dp[i] = M + 1;
            }

            for (int i = 0; i < N; i++)
            {
                for (int j = a[i]; j <= M; j++)
                {
                    if (dp[j - a[i]] + 1 < dp[j])
                    {
                        dp[j] = dp[j - a[i]] + 1;
                    }
                }
            }

            System.out.println(dp[M]);
        }

        sc.close();
    }
}
