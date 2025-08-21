package apresentacao;

import persistencia.ClienteDAO;
import persistencia.FornecedorDAO;
import persistencia.ProdutoDAO;
import persistencia.FuncionarioDAO;
import model.Cliente;
import model.Fornecedor;
import model.Produto;
import model.Funcionario;

import java.util.List;
import java.util.Scanner;

public class apresentacao {
    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static FornecedorDAO fornecedorDAO = new FornecedorDAO();
    private static ProdutoDAO produtoDAO = new ProdutoDAO();
    private static FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== LOJA DE PESCA ===");
            System.out.println("1. Gerenciar Clientes");
            System.out.println("2. Gerenciar Fornecedores");
            System.out.println("3. Gerenciar Produtos");
            System.out.println("4. Gerenciar Funcionários");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = lerInt();

            switch (opcao) {
                case 1 -> gerenciarClientes();
                case 2 -> gerenciarFornecedores();
                case 3 -> gerenciarProdutos();
                case 4 -> gerenciarFuncionarios();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void gerenciarClientes() {
        int op;
        do {
            System.out.println("\n-- Clientes --");
            System.out.println("1. Cadastrar Cliente");
            System.out.println("2. Listar Clientes");
            System.out.println("3. Atualizar Cliente");
            System.out.println("4. Deletar Cliente");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            op = lerInt();

            switch (op) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> atualizarCliente();
                case 4 -> deletarCliente();
                case 0 -> {}
                default -> System.out.println("Opção inválida!");
            }
        } while (op != 0);
    }

    private static void cadastrarCliente() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Cliente cliente = new Cliente(0, nome, cpf, telefone);
        clienteDAO.create(cliente);
        System.out.println("Cliente cadastrado com sucesso.");
    }

    private static void listarClientes() {
        List<Cliente> clientes = clienteDAO.readAll();
        System.out.println("\nLista de Clientes:");
        for (Cliente c : clientes) {
            System.out.println("ID: " + c.getId() + ", Nome: " + c.getNome() + ", CPF: " + c.getCpf() + ", Telefone: " + c.getTelefone());
        }
    }

    private static void atualizarCliente() {
        System.out.print("Informe o ID do cliente para atualizar: ");
        int id = lerInt();
        Cliente cliente = clienteDAO.read(id);
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        System.out.print("Nome (" + cliente.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isBlank()) cliente.setNome(nome);

        System.out.print("CPF (" + cliente.getCpf() + "): ");
        String cpf = scanner.nextLine();
        if (!cpf.isBlank()) cliente.setCpf(cpf);

        System.out.print("Telefone (" + cliente.getTelefone() + "): ");
        String telefone = scanner.nextLine();
        if (!telefone.isBlank()) cliente.setTelefone(telefone);

        clienteDAO.update(cliente);
        System.out.println("Cliente atualizado com sucesso.");
    }

    private static void deletarCliente() {
        System.out.print("Informe o ID do cliente para deletar: ");
        int id = lerInt();
        clienteDAO.delete(id);
        System.out.println("Cliente deletado com sucesso.");
    }

    private static void gerenciarFornecedores() {
        int op;
        do {
            System.out.println("\n-- Fornecedores --");
            System.out.println("1. Cadastrar Fornecedor");
            System.out.println("2. Listar Fornecedores");
            System.out.println("3. Atualizar Fornecedor");
            System.out.println("4. Deletar Fornecedor");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            op = lerInt();

            switch (op) {
                case 1 -> cadastrarFornecedor();
                case 2 -> listarFornecedores();
                case 3 -> atualizarFornecedor();
                case 4 -> deletarFornecedor();
                case 0 -> {}
                default -> System.out.println("Opção inválida!");
            }
        } while (op != 0);
    }

    private static void cadastrarFornecedor() {
        System.out.print("CNPJ: ");
        String cnpj = scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        Fornecedor f = new Fornecedor(cnpj, nome, telefone);
        fornecedorDAO.create(f);
        System.out.println("Fornecedor cadastrado com sucesso.");
    }

    private static void listarFornecedores() {
        List<Fornecedor> fornecedores = fornecedorDAO.readAll();
        System.out.println("\nLista de Fornecedores:");
        for (Fornecedor f : fornecedores) {
            System.out.println("CNPJ: " + f.getCnpj() + ", Nome: " + f.getNome() + ", Telefone: " + f.getTelefone());
        }
    }

    private static void atualizarFornecedor() {
        System.out.print("Informe o CNPJ do fornecedor para atualizar: ");
        String cnpj = scanner.nextLine();
        Fornecedor f = fornecedorDAO.read(cnpj);
        if (f == null) {
            System.out.println("Fornecedor não encontrado.");
            return;
        }

        System.out.print("Nome (" + f.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isBlank()) f.setNome(nome);

        System.out.print("Telefone (" + f.getTelefone() + "): ");
        String telefone = scanner.nextLine();
        if (!telefone.isBlank()) f.setTelefone(telefone);

        fornecedorDAO.update(f);
        System.out.println("Fornecedor atualizado com sucesso.");
    }

    private static void deletarFornecedor() {
        System.out.print("Informe o CNPJ do fornecedor para deletar: ");
        String cnpj = scanner.nextLine();
        fornecedorDAO.delete(cnpj);
        System.out.println("Fornecedor deletado com sucesso.");
    }

    private static void gerenciarProdutos() {
        int op;
        do {
            System.out.println("\n-- Produtos --");
            System.out.println("1. Cadastrar Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Atualizar Produto");
            System.out.println("4. Deletar Produto");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            op = lerInt();

            switch (op) {
                case 1 -> cadastrarProduto();
                case 2 -> listarProdutos();
                case 3 -> atualizarProduto();
                case 4 -> deletarProduto();
                case 0 -> {}
                default -> System.out.println("Opção inválida!");
            }
        } while (op != 0);
    }

    private static void cadastrarProduto() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Preço: ");
        double preco = Double.parseDouble(scanner.nextLine());
        System.out.print("CNPJ do Fornecedor: ");
        String cnpj = scanner.nextLine();

        Produto p = new Produto(0, nome, preco, cnpj);
        produtoDAO.create(p);
        System.out.println("Produto cadastrado com sucesso.");
    }

    private static void listarProdutos() {
        List<Produto> produtos = produtoDAO.readAll();
        System.out.println("\nLista de Produtos:");
        for (Produto p : produtos) {
            System.out.println("ID: " + p.getId() + ", Nome: " + p.getNome() + ", Preço: " + p.getPreco() + ", CNPJ Fornecedor: " + p.getCnpjFornecedor());
        }
    }

    private static void atualizarProduto() {
        System.out.print("Informe o ID do produto para atualizar: ");
        int id = lerInt();
        Produto p = produtoDAO.read(id);
        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        System.out.print("Nome (" + p.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isBlank()) p.setNome(nome);

        System.out.print("Preço (" + p.getPreco() + "): ");
        String precoStr = scanner.nextLine();
        if (!precoStr.isBlank()) {
            try {
                p.setPreco(Double.parseDouble(precoStr));
            } catch (NumberFormatException e) {
                System.out.println("Preço inválido. Mantendo valor anterior.");
            }
        }

        System.out.print("CNPJ do Fornecedor (" + p.getCnpjFornecedor() + "): ");
        String cnpj = scanner.nextLine();
        if (!cnpj.isBlank()) p.setCnpjFornecedor(cnpj);

        produtoDAO.update(p);
        System.out.println("Produto atualizado com sucesso.");
    }

    private static void deletarProduto() {
        System.out.print("Informe o ID do produto para deletar: ");
        int id = lerInt();
        produtoDAO.delete(id);
        System.out.println("Produto deletado com sucesso.");
    }

    private static void gerenciarFuncionarios() {
        int op;
        do {
            System.out.println("\n-- Funcionários --");
            System.out.println("1. Cadastrar Funcionário");
            System.out.println("2. Listar Funcionários");
            System.out.println("3. Atualizar Funcionário");
            System.out.println("4. Deletar Funcionário");
            System.out.println("0. Voltar");
            System.out.print("Escolha uma opção: ");
            op = lerInt();

            switch (op) {
                case 1 -> cadastrarFuncionario();
                case 2 -> listarFuncionarios();
                case 3 -> atualizarFuncionario();
                case 4 -> deletarFuncionario();
                case 0 -> {}
                default -> System.out.println("Opção inválida!");
            }
        } while (op != 0);
    }

    private static void cadastrarFuncionario() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();

        Funcionario funcionario = new Funcionario(nome, cargo);
        funcionarioDAO.create(funcionario);
        System.out.println("Funcionário cadastrado com sucesso.");
    }

    private static void listarFuncionarios() {
        List<Funcionario> funcionarios = funcionarioDAO.readAll();
        System.out.println("\nLista de Funcionários:");
        for (Funcionario f : funcionarios) {
            System.out.println("ID: " + f.getId() + ", Nome: " + f.getNome() + ", Cargo: " + f.getCargo());
        }
    }

    private static void atualizarFuncionario() {
        System.out.print("Informe o ID do funcionário para atualizar: ");
        int id = lerInt();
        Funcionario f = funcionarioDAO.read(id);
        if (f == null) {
            System.out.println("Funcionário não encontrado.");
            return;
        }

        System.out.print("Nome (" + f.getNome() + "): ");
        String nome = scanner.nextLine();
        if (!nome.isBlank()) f.setNome(nome);

        System.out.print("Cargo (" + f.getCargo() + "): ");
        String cargo = scanner.nextLine();
        if (!cargo.isBlank()) f.setCargo(cargo);

        funcionarioDAO.update(f);
        System.out.println("Funcionário atualizado com sucesso.");
    }

    private static void deletarFuncionario() {
        System.out.print("Informe o ID do funcionário para deletar: ");
        int id = lerInt();
        funcionarioDAO.delete(id);
        System.out.println("Funcionário deletado com sucesso.");
    }

    private static int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número válido: ");
            }
        }
    }
}
