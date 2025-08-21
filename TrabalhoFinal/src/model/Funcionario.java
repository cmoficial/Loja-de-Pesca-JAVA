package model;

public class Funcionario extends Pessoa {
    private int id;
    private String cargo;

    public Funcionario(int id, String nome, String cargo) {
        super(nome);
        this.id = id;
        this.cargo = cargo;
    }

    public Funcionario(String nome, String cargo) {
        this(0, nome, cargo);
    }

    public int getId() { return id; }
    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    @Override
    public String toString() {
        return "Funcionario [ID=" + id + ", Nome=" + nome + ", Cargo=" + cargo + "]";
    }
}