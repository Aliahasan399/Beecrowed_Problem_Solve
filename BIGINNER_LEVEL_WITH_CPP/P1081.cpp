#include <iostream>
#include <vector>

using namespace std;

int dfs(int u, int depth, vector<vector<int> > &adj, vector<bool> &visited, vector<bool> &path)
{
    visited[u] = true;
    path[u] = true;
    int lines = 0;

    for (int i = 0; i < (int) adj[u].size(); i++)
    {
        int v = adj[u][i];

        if (visited[v] && !path[v])
        {
            continue;
        }

        for (int j = 0; j < 2 * (depth + 1); j++)
        {
            cout << " ";
        }

        cout << u << "-" << v;
        lines++;

        if (!visited[v])
        {
            cout << " pathR(G," << v << ")\n";
            lines += dfs(v, depth + 1, adj, visited, path);
        }
        else
        {
            cout << "\n";
        }
    }

    path[u] = false;
    return lines;
}

int main()
{
    int T;
    cin >> T;

    for (int c = 1; c <= T; c++)
    {
        int V, E;
        cin >> V >> E;
        vector<vector<int> > adj(V);
        vector<bool> visited(V, false);
        vector<bool> path(V, false);

        for (int i = 0; i < E; i++)
        {
            int u, v;
            cin >> u >> v;
            adj[u].push_back(v);
        }

        cout << "Caso " << c << ":\n";

        for (int v = 0; v < V; v++)
        {
            if (!visited[v])
            {
                if (dfs(v, 0, adj, visited, path) > 0)
                {
                    cout << "\n";
                }
            }
        }
    }

    return 0;
}
