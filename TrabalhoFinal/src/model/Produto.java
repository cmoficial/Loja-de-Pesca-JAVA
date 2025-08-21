package model;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private String cnpjFornecedor;

    public Produto(int id, String nome, double preco, String cnpjFornecedor) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.cnpjFornecedor = cnpjFornecedor;
    }

    public Produto(String nome, double preco, String cnpjFornecedor) {
        this(0, nome, preco, cnpjFornecedor);
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public String getCnpjFornecedor() { return cnpjFornecedor; }

    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setCnpjFornecedor(String cnpjFornecedor) { this.cnpjFornecedor = cnpjFornecedor; }

    @Override
    public String toString() {
        return "Produto [ID=" + id + ", Nome=" + nome + ", Preço=" + preco + ", CNPJ Fornecedor=" + cnpjFornecedor + "]";
    }
}