import java.util.Scanner;

//scanner
public class Leitura {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        System.out.println("Digite seu filme favorito");
        String filme = leitura.nextLine();

        System.out.println("Digite o ano do filme: ");
        int anoDeLancamento = leitura.nextInt();

        System.out.println("Qual nota você dá para o filme?");
        double notaFilme = leitura.nextDouble();

        System.out.println(filme);
        System.out.println(anoDeLancamento);
        System.out.println(notaFilme);

    }
}
