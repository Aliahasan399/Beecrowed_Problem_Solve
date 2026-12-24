import java.util.Scanner;
import java.util.Stack;

public class P1069
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        String s;

        for (int t = 0; t < T; t++)
        {
            s = sc.next();
            Stack<Character> pile = new Stack<Character>();
            int count = 0;

            for (int i = 0; i < s.length(); i++)
            {
                char c = s.charAt(i);

                if (c == '.')
                {
                    continue;
                }

                if (c == '>' && !pile.empty() && pile.peek() == '<')
                {
                    pile.pop();
                    count++;
                }
                else
                {
                    pile.push(c);
                }
            }

            System.out.println(count);
        }

        sc.close();
    }
}
