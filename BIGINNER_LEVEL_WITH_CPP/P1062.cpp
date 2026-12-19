#include <iostream>
#include <vector>
#include <stack>

using namespace std;

bool pode(int N, vector<int> &seq)
{
    stack<int> station;
    int prox = 1;

    for (int i = 0; i < N; i++)
    {
        while ((station.empty() || station.top() != seq[i]) && prox <= N)
        {
            station.push(prox);
            prox++;
        }

        if (!station.empty() && station.top() == seq[i])
        {
            station.pop();
        }
        else
        {
            return false;
        }
    }

    return true;
}

int main()
{
    int N;

    while (cin >> N && N != 0)
    {
        int first;
        cin >> first;

        while (first != 0)
        {
            vector<int> seq(N);
            seq[0] = first;

            for (int i = 1; i < N; i++)
            {
                cin >> seq[i];
            }

            if (pode(N, seq))
            {
                cout << "Yes\n";
            }
            else
            {
                cout << "No\n";
            }

            cin >> first;
        }

        cout << "\n";
    }

    return 0;
}
