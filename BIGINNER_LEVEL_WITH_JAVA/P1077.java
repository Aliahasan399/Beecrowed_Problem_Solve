import java.util.Scanner;
import java.util.Stack;

public class P1077
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine());

        for (int t = 0; t < N; t++)
        {
            String s = sc.nextLine();
            Stack<Character> op = new Stack<Character>();
            String out = "";

            for (int i = 0; i < s.length(); i++)
            {
                char c = s.charAt(i);

                if (Character.isLetterOrDigit(c))
                {
                    out += c;
                }
                else if (c == '(')
                {
                    op.push(c);
                }
                else if (c == ')')
                {
                    while (op.peek() != '(')
                    {
                        out += op.pop();
                    }
                    op.pop();
                }
                else
                {
                    while (!op.empty() && op.peek() != '(' && prec(op.peek()) >= prec(c))
                    {
                        if (c == '^' && prec(op.peek()) == prec(c))
                        {
                            break;
                        }
                        out += op.pop();
                    }
                    op.push(c);
                }
            }

            while (!op.empty())
            {
                out += op.pop();
            }

            System.out.println(out);
        }

        sc.close();
    }

    static int prec(char c)
    {
        if (c == '^')
        {
            return 3;
        }
        if (c == '*' || c == '/')
        {
            return 2;
        }
        return 1;
    }
}
