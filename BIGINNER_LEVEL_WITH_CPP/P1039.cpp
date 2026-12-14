#include <iostream>

using namespace std;

int main()
{
    long long r1, x1, y1, r2, x2, y2;

    while (cin >> r1 >> x1 >> y1 >> r2 >> x2 >> y2)
    {
        long long dx = x1 - x2;
        long long dy = y1 - y2;
        long long d = dx * dx + dy * dy;

        if (r1 >= r2 && d <= (r1 - r2) * (r1 - r2))
        {
            cout << "RICO\n";
        }
        else
        {
            cout << "MORTO\n";
        }
    }

    return 0;
}
