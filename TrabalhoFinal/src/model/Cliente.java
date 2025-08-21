package model;

public class Cliente extends Pessoa {
    private int id;
    private String cpf;
    private String telefone;

    public Cliente(int id, String nome, String cpf, String telefone) {
        super(nome);
        this.id = id;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public Cliente(String nome, String cpf, String telefone) {
        this(0, nome, cpf, telefone);
    }

    public int getId() { return id; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString() {
        return "Cliente [ID=" + id + ", Nome=" + nome + ", CPF=" + cpf + ", Telefone=" + telefone + "]";
    }
}  