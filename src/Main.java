
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        // aq eu to criando um objeto Onigiri real

        Onigiri onigiriDeSalmao = new Onigiri(
                "Salmão",
                "Shari (arroz de sushi)",
                Arrays.asList("Arroz", "Salmão Grelhado", "Alga Nori")
        );

        // criamos o objeto onigiri de salmao
        System.out.println("--- Onigiri Criado ---");
        System.out.println(onigiriDeSalmao.toString());

        // podemos usar os getters para pegar informações específicas
        System.out.println("\nSabor do Onigiri: " + onigiriDeSalmao.getSabor());
    }
}