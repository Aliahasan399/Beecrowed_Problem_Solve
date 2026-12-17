import java.util.Arrays;
import java.util.Scanner;

public class P1055
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++)
        {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++)
            {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            if (n == 1)
            {
                System.out.println("Case " + t + ": 0");
                continue;
            }

            int best = Math.max(soma(a), soma(reverse(a)));

            System.out.println("Case " + t + ": " + best);
        }

        sc.close();
    }

    static int[] reverse(int[] a)
    {
        int[] r = new int[a.length];

        for (int i = 0; i < a.length; i++)
        {
            r[i] = a[a.length - 1 - i];
        }

        return r;
    }

    static int soma(int[] a)
    {
        int n = a.length;
        int[] out = new int[n];
        int k = 0;

        out[k++] = a[(n + 1) / 2 - 1];
        out[k++] = a[n - 1];

        for (int i = 0; i < n / 2 - 1; i++)
        {
            out[k++] = a[i];
            out[k++] = a[n - i - 2];
        }

        if (n % 2 == 1)
        {
            out[k++] = a[(n + 1) / 2 - 2];
        }

        int total = 0;

        for (int i = 1; i < n; i++)
        {
            total += Math.abs(out[i] - out[i - 1]);
        }

        return total;
    }
}
