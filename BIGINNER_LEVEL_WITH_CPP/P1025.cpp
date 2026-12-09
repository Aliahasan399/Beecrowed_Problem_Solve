#include <iostream>
#include <algorithm>
#include <vector>

using namespace std;

int main()
{
    int N, Q;
    int caso = 0;

    while (cin >> N >> Q)
    {
        if (N == 0 && Q == 0)
        {
            break;
        }

        vector<int> marble(N);

        for (int i = 0; i < N; i++)
        {
            cin >> marble[i];
        }

        sort(marble.begin(), marble.end());

        caso++;
        cout << "CASE# " << caso << ":\n";

        for (int i = 0; i < Q; i++)
        {
            int x;
            cin >> x;

            int p = lower_bound(marble.begin(), marble.end(), x) - marble.begin() + 1;

            if (p <= N && marble[p - 1] == x)
            {
                cout << x << " found at " << p << "\n";
            }
            else
            {
                cout << x << " not found\n";
            }
        }
    }

    return 0;
}
