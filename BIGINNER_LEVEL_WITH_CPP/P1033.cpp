#include <iostream>
#include <utility>

using namespace std;

pair<long long, long long> fib(long long n, long long m)
{
    if (n == 0)
    {
        return make_pair(0, 1 % m);
    }

    pair<long long, long long> half = fib(n / 2, m);
    long long a = half.first;
    long long b = half.second;
    long long t = (2 * b - a) % m;

    if (t < 0)
    {
        t += m;
    }

    long long c = (a * t) % m;
    long long d = (a * a + b * b) % m;

    if (n % 2 == 0)
    {
        return make_pair(c, d);
    }

    return make_pair(d, (c + d) % m);
}

int main()
{
    long long n, b;
    int caso = 0;

    while (cin >> n >> b)
    {
        if (n == 0 && b == 0)
        {
            break;
        }

        long long f = fib(n, b).second;
        long long last = (2 * f - 1) % b;

        if (last < 0)
        {
            last += b;
        }

        caso++;
        cout << "Case " << caso << ": " << n << " " << b << " " << last << "\n";
    }

    return 0;
}
