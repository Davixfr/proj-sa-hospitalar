package com.hospitalar.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.hospitalar.util.ConnectionFactory;

public class LeitoDAO {

    // C - CRUD (Create)
    public void salvar(Leito leito) throws SQLException{
        String sql = "INSERT INTO leito(numero_quarto, tipo, ocupado) values (?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setString(1,leito.getNumeroQuarto());
                stmt.setString(2,leito.getTipo());
                stmt.setBoolean(3,leito.isOcupado());
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        leito.setId(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
    public List<Leito> listarTodos() throws SQLException {
        List<Leito> leitos = new ArrayList<>();
        String sql = "SELECT * FROM leito";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Leito l = new Leito(
                        rs.getInt("id_leito"),
                        rs.getString("numero_quarto"),
                        rs.getString("tipo"),
                        rs.getBoolean("ocupado")
                    );
                    leitos.add(l);
                }
            }
        return leitos;
    }

    public List<Leito> listarDisponiveis() throws SQLException {
        List<Leito> leitos = new ArrayList<>();
        String sql = "SELECT * FROM leito WHERE ocupado = FALSE";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Leito l = new Leito(
                        rs.getInt("id_leito"),
                        rs.getString("numero_quarto"),
                        rs.getString("tipo"),
                        rs.getBoolean("ocupado")
                    );
                    leitos.add(l);
                }
            }
        return leitos;
    }

    // R - CRUD (Restore com base no id)
    public Leito buscarPorId(int id) throws SQLException{
        String sql = "Select * from leito where id_leito = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Leito(
                            rs.getInt("id_leito"),
                            rs.getString("numero_quarto"),
                            rs.getString("tipo"),
                            rs.getBoolean("ocupado")
                        );
                        }
                    }
                }
            return null;
        }

    public Leito buscarPorNumero(String numeroQuarto) throws SQLException{
        String sql = "Select * from leito where numero_quarto = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, numeroQuarto);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Leito(
                            rs.getInt("id_leito"),
                            rs.getString("numero_quarto"),
                            rs.getString("tipo"),
                            rs.getBoolean("ocupado")
                        );
                        }
                    }
                }
            return null;
        }

    // U - CRUD (Update)
    public boolean atualizarRegistro(Leito leito) throws SQLException{
        String sql = "UPDATE leito set numero_quarto = ?, tipo = ? where id_leito = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1,leito.getNumeroQuarto());
                stmt.setString(2,leito.getTipo());
                stmt.setInt(3,leito.getId());

                return stmt.executeUpdate() > 0;
        }

    }

    public boolean atualizarRegistroOcupado(Leito leito) throws SQLException{
        String sql = "UPDATE leito set ocupado = ? where id_leito = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setBoolean(1,leito.isOcupado());
                stmt.setInt(2,leito.getId());

                return stmt.executeUpdate() > 0;
        }

    }

    // D - CRUD (Delete)
    public boolean excluir(int id) throws SQLException{
        String sql = "DELETE FROM leito where id_leito = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id);
                return stmt.executeUpdate()> 0;
        } 
    }      

}
