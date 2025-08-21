package persistencia;

import model.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorDAO implements DAO<Fornecedor> {

    @Override
    public void create(Fornecedor f) {
        String sql = "INSERT INTO Fornecedor (CNPJ, nome, telefone) VALUES (?, ?, ?)";
        try (Connection conn = conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getCnpj());
            ps.setString(2, f.getNome());
            ps.setString(3, f.getTelefone());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir fornecedor", e);
        }
    }

    @Override
    public Fornecedor read(int id) {
        throw new UnsupportedOperationException("Use read(String cnpj) para Fornecedor.");
    }

    public Fornecedor read(String cnpj) {
        String sql = "SELECT * FROM Fornecedor WHERE CNPJ = ?";
        try (Connection conn = conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cnpj);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Fornecedor(
                        rs.getString("CNPJ"),
                        rs.getString("nome"),
                        rs.getString("telefone")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao ler fornecedor", e);
        }
        return null;
    }

    @Override
    public List<Fornecedor> readAll() {
        List<Fornecedor> fornecedores = new ArrayList<>();
        String sql = "SELECT * FROM Fornecedor";
        try (Connection conn = conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                fornecedores.add(new Fornecedor(
                        rs.getString("CNPJ"),
                        rs.getString("nome"),
                        rs.getString("telefone")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar fornecedores", e);
        }
        return fornecedores;
    }

    @Override
    public void update(Fornecedor f) {
        String sql = "UPDATE Fornecedor SET nome = ?, telefone = ? WHERE CNPJ = ?";
        try (Connection conn = conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getNome());
            ps.setString(2, f.getTelefone());
            ps.setString(3, f.getCnpj());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar fornecedor", e);
        }
    }

    @Override
    public void delete(int id) {
        throw new UnsupportedOperationException("Use delete(String cnpj) para Fornecedor.");
    }

    public void delete(String cnpj) {
        String sql = "DELETE FROM Fornecedor WHERE CNPJ = ?";
        try (Connection conn = conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cnpj);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar fornecedor", e);
        }
    }
}
