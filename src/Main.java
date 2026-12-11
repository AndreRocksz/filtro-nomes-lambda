import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<String> nomes = List.of(
                "Ana",
                "Bruno",
                "Carlos",
                "Amanda",
                "Beatriz",
                "André"
        );

        FiltroNome filtro = nome -> nome.startsWith("A");

        nomes.stream().filter(nome -> filtro.testar(nome)).forEach(System.out::println);
    }
}
