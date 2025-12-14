import java.util.ArrayList;
import java.util.List;

// Classe pesada de construir (contém uma grande lista)
class NumberList implements Cloneable {

    private List<Integer> numbers;

    // Construtor "caro": cria uma lista grande (simulando processamento)
    public NumberList() {
        System.out.println("Construindo lista de 200 números...");
        this.numbers = new ArrayList<>();
        for (int i = 1; i <= 200; i++) {
            numbers.add(i);
        }
    }

    // Construtor auxiliar para clonar
    private NumberList(List<Integer> numbers) {
        this.numbers = new ArrayList<>(numbers); // cópia profunda da lista
    }

    // Método clone (padrão Prototype)
    @Override
    public NumberList clone() {
        System.out.println("Clonando lista (Prototype)...");
        return new NumberList(this.numbers);
    }

    public void addNumber(int n) {
        numbers.add(n);
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public void printSummary() {
        int size = numbers.size();
        System.out.println("Tamanho: " + size +
                ", últimos: " + numbers.subList(Math.max(0, size - 5), size));
    }
}

// Classe de teste
public class Main {
    public static void main(String[] args) {

        // Cria a lista base (custoso)
        NumberList original = new NumberList();

        // Faz um clone (rápido)
        NumberList clone1 = original.clone();
        NumberList clone2 = original.clone();

        // Modifica um clone sem afetar o outro
        clone1.addNumber(201);
        clone2.addNumber(300);

        // Exibe resultados
        System.out.println("\nResumo das listas:");
        System.out.print("Original -> "); original.printSummary();
        System.out.print("Clone 1  -> "); clone1.printSummary();
        System.out.print("Clone 2  -> "); clone2.printSummary();

        // Teste de referência
        System.out.println("\nOriginal e Clone1 são o mesmo objeto? " + (original == clone1));
    }
}
