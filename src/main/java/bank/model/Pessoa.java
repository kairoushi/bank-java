package bank.model;

public abstract class Pessoa {
    private String nome;
    private Long id;
    private String email;
    private String cpfCnpj;


    public Pessoa(String nome, String cpfCnpj) {
        this.nome = nome;
        this.cpfCnpj = cpfCnpj;
    }

    public Pessoa(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

}


/* TODO
 - Gerar um ID automáticamente com base no timestamp no constructor
 - Pesquisar sobre UUID*/

