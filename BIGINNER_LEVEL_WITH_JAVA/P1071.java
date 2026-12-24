import java.util.Scanner;

public class P1071
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int Y = sc.nextInt();
        int lo;
        int hi;
        int sum = 0;

        if (X < Y)
        {
            lo = X + 1;
            hi = Y - 1;
        }
        else
        {
            lo = Y + 1;
            hi = X - 1;
        }

        for (int i = lo; i <= hi; i++)
        {
            if (i % 2 != 0)
            {
                sum += i;
            }
        }

        System.out.println(sum);

        sc.close();
    }
}
