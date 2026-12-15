#include <iostream>

using namespace std;

int main()
{
    int D;
    cin >> D;

    if (D == 61)
    {
        cout << "Brasilia\n";
    }
    else if (D == 71)
    {
        cout << "Salvador\n";
    }
    else if (D == 11)
    {
        cout << "Sao Paulo\n";
    }
    else if (D == 21)
    {
        cout << "Rio de Janeiro\n";
    }
    else if (D == 32)
    {
        cout << "Juiz de Fora\n";
    }
    else if (D == 19)
    {
        cout << "Campinas\n";
    }
    else if (D == 27)
    {
        cout << "Vitoria\n";
    }
    else if (D == 31)
    {
        cout << "Belo Horizonte\n";
    }
    else
    {
        cout << "DDD nao cadastrado\n";
    }

    return 0;
}
