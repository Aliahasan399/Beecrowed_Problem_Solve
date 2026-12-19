import java.util.Scanner;

public class P1061
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String label;
        String colon;
        int d1, h1, m1, s1, d2, h2, m2, s2;

        label = sc.next();
        d1 = sc.nextInt();
        h1 = sc.nextInt();
        colon = sc.next();
        m1 = sc.nextInt();
        colon = sc.next();
        s1 = sc.nextInt();

        label = sc.next();
        d2 = sc.nextInt();
        h2 = sc.nextInt();
        colon = sc.next();
        m2 = sc.nextInt();
        colon = sc.next();
        s2 = sc.nextInt();

        int begin = d1 * 86400 + h1 * 3600 + m1 * 60 + s1;
        int end = d2 * 86400 + h2 * 3600 + m2 * 60 + s2;
        int diff = end - begin;

        int W = diff / 86400;
        diff = diff % 86400;
        int X = diff / 3600;
        diff = diff % 3600;
        int Y = diff / 60;
        int Z = diff % 60;

        System.out.println(W + " dia(s)");
        System.out.println(X + " hora(s)");
        System.out.println(Y + " minuto(s)");
        System.out.println(Z + " segundo(s)");

        sc.close();
    }
}
