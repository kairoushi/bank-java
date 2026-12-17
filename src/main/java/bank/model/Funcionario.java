package bank.model;

public class Funcionario extends Pessoa {
    private double salario;
    private String cargo;

    public Funcionario(String nome, String cpfCnpj, double salario, String cargo) {
        super(nome, cpfCnpj);
        this.salario = salario;
        this.cargo = cargo;
    }

    public Funcionario (){
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "salario=" + salario +
                ", cargo='" + cargo + '\'' +
                '}';
    }
}
