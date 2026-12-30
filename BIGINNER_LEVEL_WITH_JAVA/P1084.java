import java.util.Scanner;

public class P1084
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            int N = sc.nextInt();
            int D = sc.nextInt();

            if (N == 0 && D == 0)
            {
                break;
            }

            String s = sc.next();
            StringBuilder stack = new StringBuilder();

            for (int i = 0; i < N; i++)
            {
                char c = s.charAt(i);

                while (D > 0 && stack.length() > 0 && stack.charAt(stack.length() - 1) < c)
                {
                    stack.deleteCharAt(stack.length() - 1);
                    D--;
                }

                stack.append(c);
            }

            if (D > 0)
            {
                stack.setLength(stack.length() - D);
            }

            System.out.println(stack);
        }

        sc.close();
    }
}
