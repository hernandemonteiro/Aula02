import java.util.ArrayList;
import java.util.List;

// Componente
abstract class Funcionario {
    private String nome;
    private String departamento;
    private int salario;

    // Construtor
    public Funcionario(String nome, String departamento, int salario) {
        this.nome = nome;
        this.departamento = departamento;
        this.salario = salario;
    }
    
    @Override
    public String toString() {
        return "Funcionário: [Nome: " + nome +
               ", Departamento: " + departamento +
               ", Salário: " + salario + 
               ", Número subordinados: " + this.numeroSub() + "]";
    }
    
    abstract public int numeroSub();
    abstract public void listar();
}  

// Objeto simples
class FuncionarioSimples extends Funcionario {
    // Construtor
    public FuncionarioSimples(String nome, String departamento, int salario) {
        super(nome, departamento, salario);
    } 
    
    @Override
    public int numeroSub() {
        return 0;
    }
    
    @Override
    public void listar() {
        System.out.println( this.toString() );
    }
}

// Objeto composto
class FuncionarioChefe extends Funcionario {
    private List<Funcionario> subordinados;

    // Construtor
    public FuncionarioChefe(String nome, String departamento, int salario) {
        super(nome, departamento, salario);
        subordinados = new ArrayList<Funcionario>();
    }

    public void adicionar(Funcionario f) {
        subordinados.add(f);
    }

    public void remover(Funcionario f) {
        subordinados.remove(f);
    }

    public List<Funcionario> getSubordinados() {
        return subordinados;
    }

    @Override
    public int numeroSub() {
        return subordinados.size();
    }
    
    @Override
    public void listar() {
        System.out.println( this.toString() );
        for (Funcionario sub : subordinados) {
            sub.listar();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        FuncionarioChefe ceo = new FuncionarioChefe("João", "Administração", 30000);
        FuncionarioChefe chefeVendas = new FuncionarioChefe("Maria", "Vendas", 20000);
        FuncionarioChefe chefeMarketing = new FuncionarioChefe("Carlos", "Marketing", 20000);

        Funcionario vendedor1 = new FuncionarioSimples("Ana", "Vendas", 10000);
        Funcionario vendedor2 = new FuncionarioSimples("Pedro", "Vendas", 10000);

        Funcionario marketing1 = new FuncionarioSimples("Lucas", "Marketing", 10000);
        Funcionario marketing2 = new FuncionarioSimples("Juliana", "Marketing", 10000);

        ceo.adicionar(chefeVendas);
        ceo.adicionar(chefeMarketing);

        chefeVendas.adicionar(vendedor1);
        chefeVendas.adicionar(vendedor2);

        chefeMarketing.adicionar(marketing1);
        chefeMarketing.adicionar(marketing2);

        // Exibe toda a hierarquia
        ceo.listar();
    }
}

