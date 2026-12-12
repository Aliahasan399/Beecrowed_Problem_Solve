import java.util.ArrayList;
import java.util.Scanner;

public class P1032
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        boolean[] prime = new boolean[40001];
        int[] primes = new int[5000];
        int total = 0;

        for (int i = 2; i <= 40000; i++)
        {
            prime[i] = true;
        }

        for (int i = 2; i <= 40000; i++)
        {
            if (prime[i])
            {
                primes[total] = i;
                total++;

                for (int j = i * 2; j <= 40000; j += i)
                {
                    prime[j] = false;
                }
            }
        }

        while (true)
        {
            int n = sc.nextInt();

            if (n == 0)
            {
                break;
            }

            ArrayList<Integer> people = new ArrayList<Integer>();

            for (int i = 1; i <= n; i++)
            {
                people.add(i);
            }

            int p = 0;

            for (int i = 0; i < n - 1; i++)
            {
                p = (p + primes[i] - 1) % people.size();
                people.remove(p);
            }

            System.out.println(people.get(0));
        }

        sc.close();
    }
}
