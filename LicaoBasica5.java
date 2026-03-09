package academy;

public class LicaoBasica5 {
    public static void main (String [] args) {
        int ladoA = 2;
        int ladoB = 5;
        int ladoC = 2;

    defineTriangulo (ladoA, ladoB, ladoC);
    }
    public static void defineTriangulo (int ladoA, int ladoB, int ladoC) {
        if (ladoA == ladoB && ladoA == ladoC) {
            System.out.println("Triângulo equilátero.");
        }
        else if ((ladoA != ladoB && ladoA == ladoC) || ( ladoA == ladoB && ladoA != ladoC)) {
            System.out.println("Triângulo isósceles.");
        }
        else {
            System.out.println("Triângulo escaleno.");
        }


    }
}
