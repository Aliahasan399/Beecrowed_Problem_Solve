#include <iostream>

using namespace std;

int main()
{
    int X;
    int par = 0;
    int impar = 0;
    int positivo = 0;
    int negativo = 0;

    for (int i = 0; i < 5; i++)
    {
        cin >> X;

        if (X % 2 == 0)
        {
            par++;
        }
        else
        {
            impar++;
        }

        if (X > 0)
        {
            positivo++;
        }
        else if (X < 0)
        {
            negativo++;
        }
    }

    cout << par << " valor(es) par(es)\n";
    cout << impar << " valor(es) impar(es)\n";
    cout << positivo << " valor(es) positivo(s)\n";
    cout << negativo << " valor(es) negativo(s)\n";

    return 0;
}
