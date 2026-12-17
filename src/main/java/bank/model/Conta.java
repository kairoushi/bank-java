package bank.model;

public class Conta {
    private double saldo;
    private String id;
    private String numero;

    public Conta (double saldo, String id, String numero) {
        this.saldo = saldo;
        this.id = id;
        this.numero =  numero;
    }

    public Conta (){
    }

    public double getSaldo() {
        return saldo;
    }

    public String getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

}
