import java.util.Scanner;

public class P1042
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int x = A;
        int y = B;
        int z = C;
        int temp;

        if (x > y)
        {
            temp = x;
            x = y;
            y = temp;
        }
        if (y > z)
        {
            temp = y;
            y = z;
            z = temp;
        }
        if (x > y)
        {
            temp = x;
            x = y;
            y = temp;
        }

        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println();
        System.out.println(A);
        System.out.println(B);
        System.out.println(C);

        sc.close();
    }
}
