#include <iostream>
#include <vector>
#include <string>

using namespace std;

struct Stone
{
    char type;
    int m;
};

bool pode(int L, vector<Stone> &stone, int D)
{
    vector<bool> used(stone.size(), false);
    int pos = 0;

    for (int i = 0; i < (int) stone.size(); i++)
    {
        if (stone[i].m - pos <= L)
        {
            pos = stone[i].m;

            if (stone[i].type == 'S')
            {
                used[i] = true;
            }
        }
    }

    if (D - pos > L)
    {
        return false;
    }

    pos = D;

    for (int i = (int) stone.size() - 1; i >= 0; i--)
    {
        if (pos - stone[i].m <= L && (stone[i].type == 'B' || !used[i]))
        {
            pos = stone[i].m;
        }
    }

    return pos <= L;
}

int main()
{
    int T;
    cin >> T;

    for (int c = 1; c <= T; c++)
    {
        int N, D;
        cin >> N >> D;
        vector<Stone> stone(N);

        for (int i = 0; i < N; i++)
        {
            string s;
            cin >> s;
            stone[i].type = s[0];
            stone[i].m = stoi(s.substr(2));
        }

        int lo = 0;
        int hi = D;

        while (lo < hi)
        {
            int mid = (lo + hi) / 2;

            if (pode(mid, stone, D))
            {
                hi = mid;
            }
            else
            {
                lo = mid + 1;
            }
        }

        cout << "Case " << c << ": " << lo << "\n";
    }

    return 0;
}
