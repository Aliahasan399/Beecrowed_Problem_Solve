import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class P1088
{
    static long inversions = 0;

    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;

        while ((line = br.readLine()) != null)
        {
            if (line.trim().isEmpty())
            {
                continue;
            }

            StringTokenizer st = new StringTokenizer(line);
            int N = Integer.parseInt(st.nextToken());

            if (N == 0)
            {
                break;
            }

            int[] a = new int[N];

            for (int i = 0; i < N; i++)
            {
                a[i] = Integer.parseInt(st.nextToken());
            }

            inversions = 0;
            mergesort(a, 0, N);

            if (inversions % 2 == 1)
            {
                System.out.println("Marcelo");
            }
            else
            {
                System.out.println("Carlos");
            }
        }
    }

    static void mergesort(int[] a, int lo, int hi)
    {
        if (hi - lo <= 1)
        {
            return;
        }

        int mid = (lo + hi) / 2;
        mergesort(a, lo, mid);
        mergesort(a, mid, hi);

        int[] temp = new int[hi - lo];
        int i = lo;
        int j = mid;
        int k = 0;

        while (i < mid && j < hi)
        {
            if (a[i] <= a[j])
            {
                temp[k++] = a[i++];
            }
            else
            {
                temp[k++] = a[j++];
                inversions += mid - i;
            }
        }

        while (i < mid)
        {
            temp[k++] = a[i++];
        }
        while (j < hi)
        {
            temp[k++] = a[j++];
        }

        for (i = 0; i < k; i++)
        {
            a[lo + i] = temp[i];
        }
    }
}
