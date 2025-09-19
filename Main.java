import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // importo o tipo list, mas p/ usar preciso importar a classe ArrayList
        List<String> list = new ArrayList<>();

        list.add("Maria");
        list.add("Alex");
        list.add("Bob");
        list.add("Anna");
        list.add(2, "Marcos");

        // mostra o tamanho da lista
        System.out.println(list.size());

        // imprime o conteudo das posicoes da lista
        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("--------------------------");
        // remove posicoes q o primeiro caracter começa com M
        list.removeIf(x -> x.charAt(0) == 'M');
        for (String x : list) {
            System.out.println(x);
        }

        System.out.println("--------------------------");
        // mostra a posicao original do Bob na lista, a maria foi removida!
        System.out.println("Index of Bob " + list.indexOf("Bob"));
        System.out.println("Index of Marcos " + list.indexOf("Marco"));

        System.out.println("--------------------------");
        List<String> result = list.stream().filter(x -> x.charAt(0) == 'A').collect(Collectors.toList());

        for (String x : result) {
            System.out.println(x);
        }

        System.out.println("--------------------------");
        // serve pra procurar a primeira palavra da lista q cmc com a, se nao tiver, retorna null
        String nome = list.stream().filter(x -> x.charAt(0) == 'A').findFirst().orElse(null);
        System.out.println(nome);
        sc.close();

    }
}