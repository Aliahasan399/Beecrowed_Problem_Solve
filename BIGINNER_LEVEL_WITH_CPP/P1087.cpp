#include <iostream>
#include <cstdlib>

using namespace std;

int main()
{
    int x1, y1, x2, y2;

    while (cin >> x1 >> y1 >> x2 >> y2)
    {
        if (x1 == 0 && y1 == 0 && x2 == 0 && y2 == 0)
        {
            break;
        }

        int dx = abs(x1 - x2);
        int dy = abs(y1 - y2);

        if (dx == 0 && dy == 0)
        {
            cout << "0\n";
        }
        else if (dx == 0 || dy == 0 || dx == dy)
        {
            cout << "1\n";
        }
        else
        {
            cout << "2\n";
        }
    }

    return 0;
}
