package academy;

public class LicaoBasica7 {
    public static void main(String[] args) {
        double precoMaior = 0.30;
        double precoMenor = 0.25;
        int quantidadeMaca = 10;
        precoDeCompra(precoMaior, precoMenor, quantidadeMaca);
    }

    public static void precoDeCompra(double precoMaior, double precoMenor, int quantidadeMaca) {
        if (quantidadeMaca >= 12) {
            System.out.println("O valor total das maçãs compradas é " + precoMenor * quantidadeMaca);

        }

        else if (quantidadeMaca < 12) {
            System.out.println("O valor total das maçãs compradas é de " + precoMaior * quantidadeMaca);
        }
    }
}
