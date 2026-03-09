package academy;

public class LicaoBasica1 {
    public static void main(String[] args) {
        double valor = 100.00;
        int percentualImposto = 35;


        calculaImposto(valor, percentualImposto);
    }

    public static void calculaImposto(double valor, int percentualImposto) {
        //O método deve imprimir na tela o valor final do imposto, sendo calculado o valor multiplicado pelo percentual dividido por 100.
        //Se o percentual do imposto for acima de 30%, imprimir a mensagem: "É o Brasil."
                if (percentualImposto > 30) {
            System.out.println("É o Brasil.");
                    }
                System.out.println("O valor taxado é de " + valor * percentualImposto / 100);


        }
    }

