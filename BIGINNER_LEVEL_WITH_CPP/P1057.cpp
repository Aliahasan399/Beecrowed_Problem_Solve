#include <iostream>
#include <vector>
#include <string>
#include <queue>
#include <algorithm>

using namespace std;

int code(int a, int b, int c, int size)
{
    return (a * size + b) * size + c;
}

int move(int p, int d, vector<string> &grid, int N)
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

    if (nr < 0 || nr >= N || nc < 0 || nc >= N || grid[nr][nc] == '#')
    {
        return p;
    }

    return nr * N + nc;
}

int main()
{
    int T;
    cin >> T;

    for (int t = 1; t <= T; t++)
    {
        int N;
        cin >> N;
        vector<string> grid(N);
        vector<bool> target(N * N, false);
        vector<int> start;

        for (int i = 0; i < N; i++)
        {
            cin >> grid[i];

            for (int j = 0; j < N; j++)
            {
                char cell = grid[i][j];
                int p = i * N + j;

                if (cell == 'X')
                {
                    target[p] = true;
                }
                else if (cell == 'A' || cell == 'B' || cell == 'C')
                {
                    start.push_back(p);
                }
            }
        }

        sort(start.begin(), start.end());
        int size = N * N;
        int total = size * size * size;
        vector<int> dist(total, -1);
        queue<int> fila;
        int first = code(start[0], start[1], start[2], size);
        dist[first] = 0;
        fila.push(first);
        int answer = -1;

        while (!fila.empty() && answer == -1)
        {
            int state = fila.front();
            fila.pop();
            int a = state / (size * size);
            int b = (state / size) % size;
            int c = state % size;

            if (target[a] && target[b] && target[c])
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
                    swap(x, y);
                }
                if (y > z)
                {
                    swap(y, z);
                }
                if (x > y)
                {
                    swap(x, y);
                }

                int next = code(x, y, z, size);

                if (dist[next] == -1)
                {
                    dist[next] = dist[state] + 1;
                    fila.push(next);
                }
            }
        }

        cout << "Case " << t << ": ";

        if (answer == -1)
        {
            cout << "trapped\n";
        }
        else
        {
            cout << answer << "\n";
        }
    }

    return 0;
}
