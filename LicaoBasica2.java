package academy;

public class LicaoBasica2 {
    public static void main(String[] args) {
        int idade = 19;
        char sexo = 'R';

        verificaAlistamento(idade, sexo);
    }

    public static void verificaAlistamento(int idade, char sexo) {

        if (sexo != 'F' && sexo != 'M')  {
            System.out.println("Sexo inválido.");
            return;
        }
        if (idade >= 18 && sexo == 'M') {
            System.out.println("Deve se alistar.");
        }
        else {
            System.out.println("Não deve se alistar.");
        }

    }
}
