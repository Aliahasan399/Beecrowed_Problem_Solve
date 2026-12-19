import java.util.Scanner;
import java.util.Stack;

public class P1063
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            int N = sc.nextInt();

            if (N == 0)
            {
                break;
            }

            String[] in = new String[N];
            String[] out = new String[N];

            for (int i = 0; i < N; i++)
            {
                in[i] = sc.next();
            }
            for (int i = 0; i < N; i++)
            {
                out[i] = sc.next();
            }

            Stack<String> station = new Stack<String>();
            String moves = "";
            int p = 0;
            boolean ok = true;

            for (int i = 0; i < N && ok; i++)
            {
                while ((station.empty() || !station.peek().equals(out[i])) && p < N)
                {
                    station.push(in[p]);
                    moves += "I";
                    p++;
                }

                if (!station.empty() && station.peek().equals(out[i]))
                {
                    station.pop();
                    moves += "R";
                }
                else
                {
                    ok = false;
                }
            }

            if (ok)
            {
                System.out.println(moves);
            }
            else
            {
                System.out.println("Impossible");
            }
        }

        sc.close();
    }
}
