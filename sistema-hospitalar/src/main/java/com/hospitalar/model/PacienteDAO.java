package com.hospitalar.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.hospitalar.util.ConnectionFactory;

public class PacienteDAO {

    // C - CRUD (Create)
    public void salvar(Paciente paciente) throws SQLException{
        String sql = "INSERT INTO paciente(nome, cpf, data_nascimento) values (?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setString(1,paciente.getNome());
                stmt.setString(2,paciente.getCpf());
                stmt.setDate(3,java.sql.Date.valueOf(paciente.getDataNascimento()));
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        paciente.setId(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
    public List<Paciente> listarTodos() throws SQLException {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT * FROM paciente";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Paciente p = new Paciente(
                        rs.getInt("id_paciente"),
                        rs.getString("nome"),
                        rs.getString("cpf"),
                        rs.getDate("data_nascimento").toLocalDate()
                    );
                    pacientes.add(p);
                }
            }
        return pacientes;
    }

    // R - CRUD (Restore com base no id)
    public Paciente buscarPorId(int id) throws SQLException{
        String sql = "Select * from paciente where id_paciente = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Paciente(
                            rs.getInt("id_paciente"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getDate("data_nascimento").toLocalDate()
                        );
                        }
                    }
                }
            return null;
        }

    public Paciente buscarPorCPF(String cpf) throws SQLException{
        String sql = "Select * from paciente where cpf = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, cpf);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Paciente(
                            rs.getInt("id_paciente"),
                            rs.getString("nome"),
                            rs.getString("cpf"),
                            rs.getDate("data_nascimento").toLocalDate()
                        );
                        }
                    }
                }
            return null;
        }

    // U - CRUD (Update)
    public boolean atualizarRegistro(Paciente paciente) throws SQLException{
        String sql = "UPDATE paciente set nome = ?, cpf = ?, data_nascimento = ? where id_paciente = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1,paciente.getNome());
                stmt.setString(2,paciente.getCpf());
                stmt.setDate(3,java.sql.Date.valueOf(paciente.getDataNascimento()));
                stmt.setInt(4,paciente.getId());

                return stmt.executeUpdate() > 0;
        }

    }

    // D - CRUD (Delete)
    public boolean excluir(String cpf) throws SQLException{
        String sql = "DELETE FROM paciente where cpf = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setString(1, cpf);
                return stmt.executeUpdate()> 0;
        } 
    }      

}
