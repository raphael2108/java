package academy;

public class LicaoBasica4 {
    public static void main(String[] args) {
        String nomeDoEk = "Blocker Zeromus";
        int levelDoEk = 239;
        int vidaDoEk = 73;

        castaSkill(nomeDoEk, levelDoEk, vidaDoEk);

    }

    public static void castaSkill(String nomeDoEk, int levelDoEk, int vidaDoEk) {



          if (vidaDoEk == 100) {
              System.out.println(nomeDoEk + " [" + levelDoEk + "]: " + " Exori mas");

        }
          else if (vidaDoEk > 90 && vidaDoEk < 100) {
              System.out.println(nomeDoEk + " [" + levelDoEk + "]: " + "Exori gran");

        }
          else if (vidaDoEk < 90 && vidaDoEk > 50) {
              System.out.println(nomeDoEk + " [" + levelDoEk + "]: " + "Exori");

        }
          else if (vidaDoEk < 50) {
              System.out.println(nomeDoEk + " [" + levelDoEk + "]: " + "Exori gran ico");

        }

    }

}
