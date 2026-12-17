import java.util.Arrays;
import java.util.Scanner;

public class P1058
{
    static String ring;
    static long[][] memo;

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++)
        {
            int P = sc.nextInt();
            String s = sc.next();
            ring = s + s;
            memo = new long[2 * P + 5][2 * P + 5];

            for (int i = 0; i < memo.length; i++)
            {
                Arrays.fill(memo[i], -1);
            }

            long total = 0;

            for (int a = 1; a < P; a++)
            {
                for (int b = a + 1; b < P; b++)
                {
                    int red = 0;

                    if (ring.charAt(0) == 'R')
                    {
                        red++;
                    }
                    if (ring.charAt(a) == 'R')
                    {
                        red++;
                    }
                    if (ring.charAt(b) == 'R')
                    {
                        red++;
                    }

                    if (red > 1)
                    {
                        continue;
                    }

                    total += dfs(1, a) * dfs(a + 1, b) * dfs(b + 1, P);
                }
            }

            System.out.println("Case " + t + ": " + total);
        }

        sc.close();
    }

    static long dfs(int l, int r)
    {
        int gap = r - l;

        if (gap == 0)
        {
            return 1;
        }
        if (gap % 3 != 0)
        {
            return 0;
        }
        if (memo[l][r] != -1)
        {
            return memo[l][r];
        }

        long total = 0;

        for (int a = l + 1; a < r; a++)
        {
            for (int b = a + 1; b < r; b++)
            {
                int red = 0;

                if (ring.charAt(l) == 'R')
                {
                    red++;
                }
                if (ring.charAt(a) == 'R')
                {
                    red++;
                }
                if (ring.charAt(b) == 'R')
                {
                    red++;
                }

                if (red > 1)
                {
                    continue;
                }

                total += dfs(l + 1, a) * dfs(a + 1, b) * dfs(b + 1, r);
            }
        }

        memo[l][r] = total;
        return total;
    }
}
