// Interface do Botão
interface Botao {
    void desenhar();
}

// Interface da Janela
interface Janela {
    void abrir();
}

// Botões para Windows
class BotaoWindows implements Botao {
    public void desenhar() {
        System.out.println("Desenhando botão estilo Windows");
    }
}

// Janelas para Windows
class JanelaWindows implements Janela {
    public void abrir() {
        System.out.println("Abrindo janela estilo Windows");
    }
}

// Botões para Mac
class BotaoMac implements Botao {
    public void desenhar() {
        System.out.println("Desenhando botão estilo Mac");
    }
}

// Janelas para Mac
class JanelaMac implements Janela {
    public void abrir() {
        System.out.println("Abrindo janela estilo Mac");
    }
}

// Botões para Debian
class BotaoDebian implements Botao {
    public void desenhar() {
        System.out.println("Desenhando botão estilo Debian");
    }
}

// Janelas para Mac
class JanelaDebian implements Janela {
    public void abrir() {
        System.out.println("Abrindo janela estilo Debian");
    }
}

interface FabricaGUI {
    Botao criarBotao();
    Janela criarJanela();
}

class FabricaWindows implements FabricaGUI {
    public Botao criarBotao() {
        return new BotaoWindows();
    }

    public Janela criarJanela() {
        return new JanelaWindows();
    }
}

class FabricaMac implements FabricaGUI {
    public Botao criarBotao() {
        return new BotaoMac();
    }

    public Janela criarJanela() {
        return new JanelaMac();
    }
}

class FabricaDebian implements FabricaGUI {
    public Botao criarBotao() {
        return new BotaoDebian();
    }

    public Janela criarJanela() {
        return new JanelaDebian();
    }
}

public class Main {
    public static void main(String[] args) {
        // Simula escolha do sistema operacional
        String sistema = "DEBIAN"; // ou "WINDOWS"

        FabricaGUI fabrica;

        if (sistema.equalsIgnoreCase("WINDOWS")) {
            fabrica = new FabricaWindows();
        } else if (sistema.equalsIgnoreCase("MAC")) {
            fabrica = new FabricaMac();
        } else if (sistema.equalsIgnoreCase("DEBIAN")) {
            fabrica = new FabricaDebian();
        } else {
			System.out.println("Fabrica inexistente!!");
			return;
		}

        Botao botao = fabrica.criarBotao();
        Janela janela = fabrica.criarJanela();

        botao.desenhar();
        janela.abrir();
    }
}