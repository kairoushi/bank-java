package bank.model;

public class ContaCredito {
    private String id;
    private String numero;

    public ContaCredito(String id, String numero) {
        this.id = id;
        this.numero =  numero;
    }

    public ContaCredito(){
    }

    public String getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }


    public void setId(String id) {
        this.id = id;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

}
