package model;

public class Fornecedor {
    private String cnpj;
    private String nome;
    private String telefone;

    public Fornecedor(String cnpj, String nome, String telefone) {
        this.cnpj = cnpj;
        this.nome = nome;
        this.telefone = telefone;
    }

    public String getCnpj() { return cnpj; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }

    public void setNome(String nome) { this.nome = nome; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    @Override
    public String toString() {
        return "Fornecedor [CNPJ=" + cnpj + ", Nome=" + nome + ", Telefone=" + telefone + "]";
    }
}