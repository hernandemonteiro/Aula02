// Interface do Produto
abstract class Forma {
    public int x;
    public int y;

    public Forma(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void desenhar() {
        System.out.printf(" nas coordenadas x=%d e y=%d\n", x, y);
    }
}

// Implementações do Produto
class Quadrado extends Forma {
    public Quadrado(int x, int y) {
        super(x, y);
    }

    @Override
    public void desenhar() {
        System.out.print("Desenhando um quadrado");
        super.desenhar();
    }
}

class Circulo extends Forma {
    public Circulo(int x, int y) {
        super(x, y);
    }

    @Override
    public void desenhar() {
        System.out.print("Desenhando um círculo");
        super.desenhar();
    }
}

class Triangulo extends Forma {
    public Triangulo(int x, int y) {
        super(x, y);
    }

    @Override
    public void desenhar() {
        System.out.print("Desenhando um triângulo");
        super.desenhar();
    }
}

// Implementação do Método Factory
class FabricaForma {

    // Método responsável por instanciar o tipo de forma
    public Forma obterForma(String tipoForma, int x, int y) {
        if (tipoForma == null) {
            return null;
        }
        if (tipoForma.equalsIgnoreCase("CIRCULO")) {
            return new Circulo(x, y);
        } else if (tipoForma.equalsIgnoreCase("TRIANGULO")) {
            return new Triangulo(x, y);
        } else if (tipoForma.equalsIgnoreCase("QUADRADO")) {
            return new Quadrado(x, y);
        }
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        FabricaForma fabrica = new FabricaForma();

        Forma forma1 = fabrica.obterForma("CIRCULO", 10, 10);
        forma1.desenhar();

        Forma forma2 = fabrica.obterForma("QUADRADO", 20, 20);
        forma2.desenhar();

        Forma forma3 = fabrica.obterForma("QUADRADO", 30, 30);
        forma3.desenhar();

        Forma forma4 = fabrica.obterForma("TRIANGULO", 40, 40);
        if (forma4 == null) {
            System.out.println("Forma desconhecida. Nenhum objeto criado.");
        }
		else
            forma4.desenhar();
    }
}
