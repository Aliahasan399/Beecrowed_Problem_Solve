import java.util.Scanner;

public class P1086
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            int N = sc.nextInt();
            int M = sc.nextInt();

            if (N == 0 && M == 0)
            {
                break;
            }

            int L = sc.nextInt();
            int K = sc.nextInt();
            int[] planks = new int[K];

            for (int i = 0; i < K; i++)
            {
                planks[i] = sc.nextInt();
            }

            int a = resolve(N, M, L, planks);
            int b = resolve(M, N, L, planks);

            if (a == 1000000000 && b == 1000000000)
            {
                System.out.println("impossivel");
            }
            else
            {
                System.out.println(Math.min(a, b));
            }
        }

        sc.close();
    }

    static int resolve(int length, int width, int L, int[] planks)
    {
        int widthCm = width * 100;

        if (widthCm % L != 0)
        {
            return 1000000000;
        }

        int rows = widthCm / L;
        int[] count = new int[10001];

        for (int i = 0; i < planks.length; i++)
        {
            if (planks[i] <= length)
            {
                count[planks[i]]++;
            }
        }

        int used = 0;
        int singles = Math.min(count[length], rows);
        count[length] -= singles;
        used += singles;
        rows -= singles;

        for (int x = 1; x <= length / 2 && rows > 0; x++)
        {
            int pairs;

            if (x * 2 == length)
            {
                pairs = Math.min(rows, count[x] / 2);
                count[x] -= 2 * pairs;
            }
            else
            {
                pairs = Math.min(rows, Math.min(count[x], count[length - x]));
                count[x] -= pairs;
                count[length - x] -= pairs;
            }

            used += 2 * pairs;
            rows -= pairs;
        }

        if (rows > 0)
        {
            return 1000000000;
        }

        return used;
    }
}
