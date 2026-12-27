#include <iostream>

using namespace std;

int main()
{
    int N;
    cin >> N;

    for (int i = 0; i < N; i++)
    {
        int X;
        cin >> X;

        if (X == 0)
        {
            cout << "NULL\n";
        }
        else
        {
            if (X % 2 == 0)
            {
                cout << "EVEN ";
            }
            else
            {
                cout << "ODD ";
            }

            if (X > 0)
            {
                cout << "POSITIVE\n";
            }
            else
            {
                cout << "NEGATIVE\n";
            }
        }
    }

    return 0;
}
