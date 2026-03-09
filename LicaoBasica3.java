package academy;

public class LicaoBasica3 {


    public static void main(String[] args) {
        float nota1 = 10;
        float nota2 = 10;
        int faltas = 5;

        calculaMedia(nota1, nota2, faltas);
    }

    public static void calculaMedia(float nota1, float nota2, int faltas) {

        float media = (nota1 + nota2) / 2;
        if (faltas >= 5) {
            System.out.println("Reprovado por falta.");
            return;
        }
        if (media == 10) {
            System.out.println("Aprovado com distinção.");
        } else if (media >= 7) {
            System.out.println("Aprovado.");
        } else if (media < 7 && media >= 4) {
            System.out.println("Recuperação.");
        } else if (media < 4) {
            System.out.println("Reprovado");
        }
    }
}