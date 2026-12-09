import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class P1026
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String linha;

        while ((linha = br.readLine()) != null)
        {
            if (linha.trim().isEmpty())
            {
                continue;
            }

            StringTokenizer st = new StringTokenizer(linha);
            long A = Long.parseLong(st.nextToken());
            long B = Long.parseLong(st.nextToken());

            System.out.println(A ^ B);
        }

        System.out.flush();
    }
}
