#include <iostream>
#include <algorithm>
#include <vector>
#include <utility>

using namespace std;

int main()
{
    int N;

    while (cin >> N)
    {
        vector<pair<int, int>> point(N);
        vector<int> cand;

        for (int i = 0; i < N; i++)
        {
            cin >> point[i].first >> point[i].second;
            cand.push_back(point[i].second + 1);
            cand.push_back(point[i].second - 1);
        }

        sort(point.begin(), point.end());
        sort(cand.begin(), cand.end());
        cand.erase(unique(cand.begin(), cand.end()), cand.end());

        int best = 0;

        for (int i = 0; i < (int) cand.size(); i++)
        {
            int a = cand[i];
            int up = 0;
            int down = 0;
            int p = 0;

            while (p < N)
            {
                int x = point[p].first;
                int u = up;
                int d = down;

                while (p < N && point[p].first == x)
                {
                    if (point[p].second == a + 1)
                    {
                        u = max(u, down + 1);
                    }
                    if (point[p].second == a - 1)
                    {
                        d = max(d, up + 1);
                    }
                    p++;
                }

                up = u;
                down = d;
            }

            best = max(best, max(up, down));
        }

        cout << best << "\n";
    }

    return 0;
}
