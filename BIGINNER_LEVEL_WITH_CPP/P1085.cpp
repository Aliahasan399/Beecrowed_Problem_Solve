#include <iostream>
#include <string>
#include <vector>
#include <queue>

using namespace std;

int main()
{
    int M;

    while (cin >> M && M != 0)
    {
        string O, D;
        cin >> O >> D;
        vector<string> lang1(M), lang2(M), word(M);
        vector<int> len(M);
        vector<char> first(M);

        for (int i = 0; i < M; i++)
        {
            cin >> lang1[i] >> lang2[i] >> word[i];
            len[i] = word[i].size();
            first[i] = word[i][0];
        }

        vector<int> dist(M, 1000000000);
        priority_queue<pair<int, int>, vector<pair<int, int> >, greater<pair<int, int> > > fila;

        for (int i = 0; i < M; i++)
        {
            if (lang1[i] == O || lang2[i] == O)
            {
                dist[i] = len[i];
                fila.push(make_pair(dist[i], i));
            }
        }

        while (!fila.empty())
        {
            pair<int, int> atual = fila.top();
            fila.pop();
            int u = atual.second;

            if (atual.first != dist[u])
            {
                continue;
            }

            for (int v = 0; v < M; v++)
            {
                if (first[u] == first[v])
                {
                    continue;
                }

                bool same = lang1[u] == lang1[v] || lang1[u] == lang2[v] ||
                            lang2[u] == lang1[v] || lang2[u] == lang2[v];

                if (same && dist[u] + len[v] < dist[v])
                {
                    dist[v] = dist[u] + len[v];
                    fila.push(make_pair(dist[v], v));
                }
            }
        }

        int answer = 1000000000;

        for (int i = 0; i < M; i++)
        {
            if (lang1[i] == D || lang2[i] == D)
            {
                if (dist[i] < answer)
                {
                    answer = dist[i];
                }
            }
        }

        if (answer == 1000000000)
        {
            cout << "impossivel\n";
        }
        else
        {
            cout << answer << "\n";
        }
    }

    return 0;
}
