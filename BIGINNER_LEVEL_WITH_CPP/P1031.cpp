#include <iostream>
#include <vector>

using namespace std;

int main()
{
    int N;

    while (cin >> N && N != 0)
    {
        for (int m = 1; ; m++)
        {
            vector<int> region;

            for (int i = 1; i <= N; i++)
            {
                region.push_back(i);
            }

            int p = 0;
            region.erase(region.begin() + p);

            while ((int) region.size() > 1)
            {
                p = (p + m - 1) % region.size();
                region.erase(region.begin() + p);
            }

            if (region[0] == 13)
            {
                cout << m << "\n";
                break;
            }
        }
    }

    return 0;
}
