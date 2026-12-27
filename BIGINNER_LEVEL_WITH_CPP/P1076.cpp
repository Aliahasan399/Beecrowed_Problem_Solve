#include <iostream>
#include <vector>
#include <queue>

using namespace std;

int main()
{
    int T;
    cin >> T;

    for (int t = 0; t < T; t++)
    {
        int start;
        cin >> start;
        int V, A;
        cin >> V >> A;

        vector<vector<int> > adj(V);

        for (int i = 0; i < A; i++)
        {
            int u, v;
            cin >> u >> v;
            adj[u].push_back(v);
            adj[v].push_back(u);
        }

        vector<bool> visited(V, false);
        queue<int> fila;
        visited[start] = true;
        fila.push(start);
        int count = 0;

        while (!fila.empty())
        {
            int u = fila.front();
            fila.pop();
            count++;

            for (int i = 0; i < (int) adj[u].size(); i++)
            {
                int v = adj[u][i];

                if (!visited[v])
                {
                    visited[v] = true;
                    fila.push(v);
                }
            }
        }

        cout << 2 * (count - 1) << "\n";
    }

    return 0;
}
