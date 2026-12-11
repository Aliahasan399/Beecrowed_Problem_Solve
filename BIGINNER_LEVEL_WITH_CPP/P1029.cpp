#include <iostream>

using namespace std;

int main()
{
    int fib[41];
    int calls[41];
    int N;

    fib[0] = 0;
    fib[1] = 1;
    calls[0] = 0;
    calls[1] = 0;

    for (int i = 2; i <= 40; i++)
    {
        fib[i] = fib[i - 1] + fib[i - 2];
        calls[i] = calls[i - 1] + calls[i - 2] + 2;
    }

    cin >> N;

    for (int i = 0; i < N; i++)
    {
        int x;
        cin >> x;

        cout << "fib(" << x << ") = " << calls[x] << " calls = " << fib[x] << "\n";
    }

    return 0;
}
