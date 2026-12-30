#include <iostream>
#include <string>
#include <stack>
#include <cctype>

using namespace std;

int prec(char c)
{
    if (c == '^')
    {
        return 6;
    }
    if (c == '*' || c == '/')
    {
        return 5;
    }
    if (c == '+' || c == '-')
    {
        return 4;
    }
    if (c == '>' || c == '<' || c == '=' || c == '#')
    {
        return 3;
    }
    if (c == '.')
    {
        return 2;
    }
    return 1;
}

bool isOperator(char c)
{
    return c == '^' || c == '*' || c == '/' || c == '+' || c == '-' ||
           c == '>' || c == '<' || c == '=' || c == '#' || c == '.' || c == '|';
}

int main()
{
    string line;

    while (getline(cin, line))
    {
        bool lexical = false;

        for (int i = 0; i < (int) line.size(); i++)
        {
            char c = line[i];

            if (c == '\r' || c == ' ' || c == '\t' || isalnum(c) ||
                c == '(' || c == ')' || isOperator(c))
            {
                continue;
            }

            lexical = true;
            break;
        }

        if (lexical)
        {
            cout << "Lexical Error!\n";
            continue;
        }

        stack<char> op;
        string out = "";
        bool expect = true;
        bool syntax = false;

        for (int i = 0; i < (int) line.size() && !syntax; i++)
        {
            char c = line[i];

            if (c == '\r' || c == ' ' || c == '\t')
            {
                continue;
            }

            if (isalnum(c))
            {
                if (!expect)
                {
                    syntax = true;
                }
                else
                {
                    out += c;
                    expect = false;
                }
            }
            else if (c == '(')
            {
                if (!expect)
                {
                    syntax = true;
                }
                else
                {
                    op.push(c);
                }
            }
            else if (c == ')')
            {
                if (expect)
                {
                    syntax = true;
                }
                else
                {
                    while (!op.empty() && op.top() != '(')
                    {
                        out += op.top();
                        op.pop();
                    }

                    if (op.empty())
                    {
                        syntax = true;
                    }
                    else
                    {
                        op.pop();
                        expect = false;
                    }
                }
            }
            else
            {
                if (expect)
                {
                    syntax = true;
                }
                else
                {
                    while (!op.empty() && op.top() != '(' &&
                           (prec(op.top()) > prec(c) || (c != '^' && prec(op.top()) == prec(c))))
                    {
                        out += op.top();
                        op.pop();
                    }

                    op.push(c);
                    expect = true;
                }
            }
        }

        if (!syntax && expect)
        {
            syntax = true;
        }

        while (!syntax && !op.empty())
        {
            if (op.top() == '(')
            {
                syntax = true;
            }
            else
            {
                out += op.top();
                op.pop();
            }
        }

        if (syntax)
        {
            cout << "Syntax Error!\n";
        }
        else
        {
            cout << out << "\n";
        }
    }

    return 0;
}
