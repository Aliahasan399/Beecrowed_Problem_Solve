#include <iostream>
#include <string>

using namespace std;

int main()
{
    string line;
    int balance;

    while (getline(cin, line))
    {
        if (line.empty())
        {
            continue;
        }

        balance = 0;

        for (int i = 0; i < (int) line.size(); i++)
        {
            if (line[i] == '(')
            {
                balance++;
            }
            else if (line[i] == ')')
            {
                balance--;
            }

            if (balance < 0)
            {
                break;
            }
        }

        if (balance == 0)
        {
            cout << "correct\n";
        }
        else
        {
            cout << "incorrect\n";
        }
    }

    return 0;
}
