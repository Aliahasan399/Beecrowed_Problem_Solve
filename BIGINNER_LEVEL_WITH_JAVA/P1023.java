import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.Arrays;

public class P1023
{
    public static void main(String[] args) throws IOException
    {
        BufferedInputStream in = new BufferedInputStream(System.in, 1 << 16);
        int[] grupo = new int[201];
        StringBuilder saida = new StringBuilder();
        int caso = 0;

        while (true)
        {
            int n = ler(in);

            if (n <= 0)
            {
                break;
            }

            Arrays.fill(grupo, 0);
            int moradores = 0;
            int consumo = 0;

            for (int i = 0; i < n; i++)
            {
                int x = ler(in);
                int y = ler(in);

                grupo[y / x] += x;
                moradores += x;
                consumo += y;
            }

            caso++;

            if (caso > 1)
            {
                saida.append("\n");
            }

            saida.append("Cidade# ").append(caso).append(":\n");

            boolean primeiro = true;

            for (int k = 0; k <= 200; k++)
            {
                if (grupo[k] > 0)
                {
                    if (!primeiro)
                    {
                        saida.append(" ");
                    }
                    saida.append(grupo[k]).append("-").append(k);
                    primeiro = false;
                }
            }

            long centavos = (long) consumo * 100 / moradores;
            saida.append("\nConsumo medio: ").append(centavos / 100).append(".");

            long resto = centavos % 100;

            if (resto < 10)
            {
                saida.append("0");
            }

            saida.append(resto).append(" m3.\n");
        }

        System.out.print(saida);
        System.out.flush();
    }

    static int ler(BufferedInputStream in) throws IOException
    {
        int c = in.read();

        while (c <= ' ')
        {
            if (c == -1)
            {
                return 0;
            }
            c = in.read();
        }

        int valor = 0;

        while (c > ' ')
        {
            valor = valor * 10 + (c - '0');
            c = in.read();
        }

        return valor;
    }
}
