import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Scanner;

public class P1057
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int t = 1; t <= T; t++)
        {
            int N = sc.nextInt();
            String[] grid = new String[N];
            boolean[] exit = new boolean[N * N];
            int[] start = new int[3];
            int k = 0;

            for (int i = 0; i < N; i++)
            {
                grid[i] = sc.next();

                for (int j = 0; j < N; j++)
                {
                    char cell = grid[i].charAt(j);
                    int p = i * N + j;

                    if (cell == 'X')
                    {
                        exit[p] = true;
                    }
                    else if (cell == 'A' || cell == 'B' || cell == 'C')
                    {
                        start[k++] = p;
                    }
                }
            }

            Arrays.sort(start);
            int size = N * N;
            int total = size * size * size;
            int[] dist = new int[total];
            Arrays.fill(dist, -1);
            ArrayDeque<Integer> fila = new ArrayDeque<Integer>();
            int first = code(start[0], start[1], start[2], size);
            dist[first] = 0;
            fila.add(first);
            int answer = -1;

            while (!fila.isEmpty() && answer == -1)
            {
                int state = fila.poll();
                int a = state / (size * size);
                int b = (state / size) % size;
                int c = state % size;

                if (exit[a] && exit[b] && exit[c])
                {
                    answer = dist[state];
                    break;
                }

                for (int d = 0; d < 4; d++)
                {
                    int x = move(a, d, grid, N);
                    int y = move(b, d, grid, N);
                    int z = move(c, d, grid, N);

                    if (x > y)
                    {
                        int temp = x;
                        x = y;
                        y = temp;
                    }
                    if (y > z)
                    {
                        int temp = y;
                        y = z;
                        z = temp;
                    }
                    if (x > y)
                    {
                        int temp = x;
                        x = y;
                        y = temp;
                    }

                    int next = code(x, y, z, size);

                    if (dist[next] == -1)
                    {
                        dist[next] = dist[state] + 1;
                        fila.add(next);
                    }
                }
            }

            System.out.print("Case " + t + ": ");

            if (answer == -1)
            {
                System.out.println("trapped");
            }
            else
            {
                System.out.println(answer);
            }
        }

        sc.close();
    }

    static int code(int a, int b, int c, int size)
    {
        return (a * size + b) * size + c;
    }

    static int move(int p, int d, String[] grid, int N)
    {
        int r = p / N;
        int c = p % N;
        int nr = r;
        int nc = c;

        if (d == 0)
        {
            nr--;
        }
        else if (d == 1)
        {
            nc++;
        }
        else if (d == 2)
        {
            nr++;
        }
        else
        {
            nc--;
        }

        if (nr < 0 || nr >= N || nc < 0 || nc >= N || grid[nr].charAt(nc) == '#')
        {
            return p;
        }

        return nr * N + nc;
    }
}
