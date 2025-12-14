// Classe Singleton - Gerenciador da Impressora
class PrinterManager {

    // Instância única da classe (estática e privada)
    private static PrinterManager instance;

    // Atributo que representa o nome da impressora
    private String printerName;

    // Construtor privado impede criação externa
    private PrinterManager(String printerName) {
        this.printerName = printerName;
    }

    // Método estático para obter a instância única
    public static PrinterManager getInstance(String printerName) {
        if (instance == null) {
            instance = new PrinterManager(printerName);
            System.out.println(">> Criada nova instância do PrinterManager!");
        } else {
            System.out.println(">> Já existe uma instância, reutilizando...");
        }
        return instance;
    }

    // Método para simular a impressão
    public void print(String message) {
        System.out.println("[" + printerName + "] imprimindo: " + message);
    }

    // Método para retornar o nome da impressora
    public String getPrinterName() {
        return printerName;
    }
}

// Classe que representa um computador que usa a impressora
class Computer {
    private PrinterManager printer;

    // Construtor recebe a referência ao singleton
    public Computer(PrinterManager printer) {
        this.printer = printer;
    }

    public void sendToPrint(String message) {
        System.out.println("Computador enviando mensagem para impressão...");
        printer.print(message);
    }

    public PrinterManager getPrinter() {
        return printer;
    }
}

// Classe principal de teste
public class Main {
    public static void main(String[] args) {

        // Primeira vez que o Singleton é acessado
        PrinterManager printer = PrinterManager.getInstance("HP LaserJet 4200");

        // Três computadores usando a mesma impressora
        Computer pc1 = new Computer(printer);
        Computer pc2 = new Computer(PrinterManager.getInstance("Outra impressora")); // Tentativa de nova
        Computer pc3 = new Computer(PrinterManager.getInstance("Impressora X"));

        // Cada computador envia uma mensagem
        pc1.sendToPrint("Relatório financeiro");
        pc2.sendToPrint("Lista de alunos");
        pc3.sendToPrint("Resultado de avaliações");

        // Teste: todos os objetos compartilham a mesma instância
        System.out.println("\n=== Testando se é o mesmo objeto ===");
        System.out.println("pc1 e pc2 usam a mesma impressora? " + (pc1.getPrinter() == pc2.getPrinter()));
        System.out.println("pc2 e pc3 usam a mesma impressora? " + (pc2.getPrinter() == pc3.getPrinter()));

        // Exibe o nome da impressora (deve ser o mesmo)
        System.out.println("Nome da impressora: " + pc1.getPrinter().getPrinterName());
    }
}
