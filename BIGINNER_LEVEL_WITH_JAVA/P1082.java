import java.util.Scanner;

public class P1082
{
    static boolean[][] edge = new boolean[26][26];
    static int[] comp = new int[26];

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        for (int c = 1; c <= T; c++)
        {
            int V = sc.nextInt();
            int E = sc.nextInt();

            for (int i = 0; i < 26; i++)
            {
                comp[i] = 0;
                for (int j = 0; j < 26; j++)
                {
                    edge[i][j] = false;
                }
            }

            for (int i = 0; i < E; i++)
            {
                String s = sc.next();
                String t = sc.next();
                int u = s.charAt(0) - 'a';
                int v = t.charAt(0) - 'a';
                edge[u][v] = true;
                edge[v][u] = true;
            }

            System.out.println("Case #" + c + ":");
            int components = 0;

            for (int i = 0; i < V; i++)
            {
                if (comp[i] == 0)
                {
                    components++;
                    dfs(i, V, components);
                    String group = "";

                    for (int j = 0; j < V; j++)
                    {
                        if (comp[j] == components)
                        {
                            group += (char) ('a' + j) + ",";
                        }
                    }

                    System.out.println(group);
                }
            }

            System.out.println(components + " connected components");
            System.out.println();
        }

        sc.close();
    }

    static void dfs(int u, int V, int components)
    {
        comp[u] = components;

        for (int v = 0; v < V; v++)
        {
            if (edge[u][v] && comp[v] == 0)
            {
                dfs(v, V, components);
            }
        }
    }
}
