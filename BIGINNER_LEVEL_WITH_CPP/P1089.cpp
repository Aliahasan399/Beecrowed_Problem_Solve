#include <iostream>
#include <vector>

using namespace std;

int main()
{
    int n;

    while (cin >> n && n != 0)
    {
        vector<int> onda(n);

        for (int i = 0; i < n; i++)
        {
            cin >> onda[i];
        }

        int picos = 0;

        for (int i = 0; i < n; i++)
        {
            int antes = onda[(i - 1 + n) % n];
            int atual = onda[i];
            int depois = onda[(i + 1) % n];

            if ((atual > antes && atual > depois) || (atual < antes && atual < depois))
            {
                picos++;
            }
        }

        cout << picos << "\n";
    }

    return 0;
}
