package com.hospitalar.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.hospitalar.util.ConnectionFactory;

public class MedicoDAO {

    // C - CRUD (Create)
    public void salvar(Medico medico) throws SQLException{
        String sql = "INSERT INTO medico(nome, crm, especialidade) values (?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setString(1,medico.getNome());
                stmt.setString(2,medico.getCrm());
                stmt.setString(3,medico.getEspecialidade());
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        medico.setId(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
    public List<Medico> listarTodos() throws SQLException {
        List<Medico> medicos = new ArrayList<>();
        String sql = "SELECT * FROM medico";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Medico m = new Medico(
                        rs.getInt("id_medico"),
                        rs.getString("nome"),
                        rs.getString("crm"),
                        rs.getString("especialidade")
                    );
                    medicos.add(m);
                }
            }
        return medicos;
    }

    // R - CRUD (Restore com base no id)
    public Medico buscarPorId(int id) throws SQLException{
        String sql = "Select * from medico where id_medico = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Medico(
                            rs.getInt("id_medico"),
                            rs.getString("nome"),
                            rs.getString("crm"),
                            rs.getString("especialidade")
                        );
                        }
                    }
                }
            return null;
        }

    public Medico buscarPorCrm(String crm) throws SQLException{
        String sql = "Select * from medico where crm = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, crm);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Medico(
                            rs.getInt("id_medico"),
                            rs.getString("nome"),
                            rs.getString("crm"),
                            rs.getString("especialidade")
                        );
                        }
                    }
                }
            return null;
        }

    // U - CRUD (Update)
    public boolean atualizarRegistro(Medico medico) throws SQLException{
        String sql = "UPDATE medico set nome = ?, crm = ?, especialidade = ? where id_medico = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1,medico.getNome());
                stmt.setString(2,medico.getCrm());
                stmt.setString(3,medico.getEspecialidade());
                stmt.setInt(4,medico.getId());

                return stmt.executeUpdate() > 0;
        }

    }

    // D - CRUD (Delete)
    public boolean excluir(String crm) throws SQLException{
        String sql = "DELETE FROM medico where crm = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, crm);
                return stmt.executeUpdate()> 0;
        } 
    }      

}
