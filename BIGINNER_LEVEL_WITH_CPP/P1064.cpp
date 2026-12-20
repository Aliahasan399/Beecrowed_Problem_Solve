#include <iostream>
#include <iomanip>

using namespace std;

int main()
{
    double X;
    double sum = 0;
    int count = 0;

    for (int i = 0; i < 6; i++)
    {
        cin >> X;

        if (X > 0)
        {
            sum += X;
            count++;
        }
    }

    cout << count << " valores positivos\n";
    cout << fixed << setprecision(1) << sum / count << "\n";

    return 0;
}
