#include <iostream>

using namespace std;

int main()
{
    double X;
    int count = 0;

    for (int i = 0; i < 6; i++)
    {
        cin >> X;

        if (X > 0)
        {
            count++;
        }
    }

    cout << count << " valores positivos\n";

    return 0;
}
