interface Bebida {
    String getDescricao();
    double getCusto();
}

class CafeSimples implements Bebida {
    @Override
    public String getDescricao() {
        return "Café simples";
    }

    @Override
    public double getCusto() {
        return 2.00;
    }
}

abstract class BebidaDecorator implements Bebida {
    protected Bebida bebida;

    public BebidaDecorator(Bebida bebida) {
        this.bebida = bebida;
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao();
    }

    @Override
    public double getCusto() {
        return bebida.getCusto();
    }
}

class ComLeite extends BebidaDecorator {
    public ComLeite(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " com leite";
    }

    @Override
    public double getCusto() {
        return bebida.getCusto() + 0.50;
    }
}

class ComChocolate extends BebidaDecorator {
    public ComChocolate(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " com chocolate";
    }

    @Override
    public double getCusto() {
        return bebida.getCusto() + 0.75;
    }
}

class ComCreme extends BebidaDecorator {
    public ComCreme(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescricao() {
        return bebida.getDescricao() + " com creme";
    }

    @Override
    public double getCusto() {
        return bebida.getCusto() + 1.00;
    }
}

public class Main {
    public static void main(String[] args) {
        Bebida cafe = new CafeSimples();
        System.out.println(cafe.getDescricao() + " custa R$" + cafe.getCusto());

        Bebida cafeLeite = new ComLeite(cafe);
        System.out.println(cafeLeite.getDescricao() + " custa R$" + cafeLeite.getCusto());

        Bebida cafeChoco = new ComChocolate(cafe);
        System.out.println(cafeChoco.getDescricao() + " custa R$" + cafeChoco.getCusto());

        Bebida cafeCreme = new ComCreme(cafe);
        System.out.println(cafeCreme.getDescricao() + " custa R$" + cafeCreme.getCusto());
        
        cafe = new ComLeite(cafe);
        System.out.println(cafe.getDescricao() + " custa R$" + cafe.getCusto());

        cafe = new ComChocolate(cafe);
        System.out.println(cafe.getDescricao() + " custa R$" + cafe.getCusto());

        cafe = new ComCreme(cafe);
        System.out.println(cafe.getDescricao() + " custa R$" + cafe.getCusto());

    }
}



