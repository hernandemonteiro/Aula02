interface Editor {
    void Maiuscula();
    void Minuscula();
}

class Texto implements Editor {
    private String texto;
    
    public Texto(String texto) {
        this.texto = texto;
    }
    
    public void Maiuscula() {
        System.out.println(texto.toUpperCase());
    }
    
    public void Minuscula() {
        System.out.println(texto.toLowerCase());
    }
}

class Texto2 {
    public String converte(String texto, int tipo) {
        if(tipo==1)
            return texto.toUpperCase();
        else
            return texto.toLowerCase();
    }
}

class Adapter implements Editor {
    private Texto2 t2;
    private String aux;
    
    public Adapter(String texto) {
        this.aux = texto;
        t2 = new Texto2();
    }
    
    @Override
    public void Maiuscula() {
        System.out.println( t2.converte(aux,1) );
    }
    
    @Override
    public void Minuscula() {
        System.out.println( t2.converte(aux,0) );
    }   
}

// Classe principal
public class Main {
    public static void main(String[] args) {
		// Texto 1 original
        Texto t1 = new Texto("Nosso Texto de Exemplo");
        t1.Maiuscula();
        t1.Minuscula();
        
        // Texto 2 com adaptador
        Adapter ad = new Adapter("Nosso Texto de Exemplo");
        ad.Maiuscula();
        ad.Minuscula();
        
        // Texto 2 sem adaptador
        Texto2 t2 = new Texto2();
        String aux = "Nosso Texto de Exemplo";
        System.out.println( t2.converte(aux,1) );
        System.out.println( t2.converte(aux,0) );
    }
}
