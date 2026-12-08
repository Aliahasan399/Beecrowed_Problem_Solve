#include <iostream>
#include <cstdlib>

using namespace std;

int gcd(int a, int b)
{
    if (b == 0)
    {
        return a;
    }
    return gcd(b, a % b);
}

int main()
{
    int N;
    cin >> N;

    for (int i = 0; i < N; i++)
    {
        int n1, d1, n2, d2, num, den;
        char barra, op;

        cin >> n1 >> barra >> d1 >> op >> n2 >> barra >> d2;

        if (op == '+')
        {
            num = n1 * d2 + n2 * d1;
            den = d1 * d2;
        }
        else if (op == '-')
        {
            num = n1 * d2 - n2 * d1;
            den = d1 * d2;
        }
        else if (op == '*')
        {
            num = n1 * n2;
            den = d1 * d2;
        }
        else
        {
            num = n1 * d2;
            den = n2 * d1;
        }

        int m = gcd(abs(num), den);

        cout << num << "/" << den << " = " << num / m << "/" << den / m << "\n";
    }

    return 0;
}
