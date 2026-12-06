package com.hospitalar.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.hospitalar.util.ConnectionFactory;

public class InternacaoDAO  {

    // C - CRUD (Create)
    public void salvar(Internacao internacao) throws SQLException{
        String sql = "INSERT INTO internacao(id_paciente, id_medico, id_leito, data_entrada) values (?,?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
                stmt.setInt(1,internacao.getId_paciente());
                stmt.setInt(2,internacao.getId_medico());
                stmt.setInt(3,internacao.getId_leito());
                stmt.setDate(4,java.sql.Date.valueOf(internacao.getDataEntrada()));
                stmt.executeUpdate();

                try(ResultSet rs = stmt.getGeneratedKeys()){
                    if(rs.next()){
                        internacao.setId(rs.getInt(1));
                    }
                }
                
        } 
    }

    // R - CRUD (Restore total)
    public List<Internacao> listarTodos() throws SQLException {
        List<Internacao> internacoes = new ArrayList<>();
        String sql = "SELECT * FROM internacao";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while (rs.next()) {
                    Internacao i = new Internacao(
                        rs.getInt("id_internacao"),
                        rs.getInt("id_paciente"),
                        rs.getInt("id_medico"),
                        rs.getInt("id_leito"),
                        rs.getDate("data_entrada").toLocalDate(),
                        rs.getDate("data_alta") != null ? rs.getDate("data_alta").toLocalDate() : null
                    );
                    internacoes.add(i);
                }
            }
        return internacoes;
    }

    // R - CRUD (Restore com base no id)
    public Internacao buscarPorId(int id) throws SQLException{
        String sql = "Select * from internacao where id_internacao = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Internacao(
                            rs.getInt("id_internacao"),
                            rs.getInt("id_paciente"),
                            rs.getInt("id_medico"),
                            rs.getInt("id_leito"),
                            rs.getDate("data_entrada").toLocalDate(),
                            rs.getDate("data_alta") != null ? rs.getDate("data_alta").toLocalDate() : null
                        );
                        }
                    }
                }
            return null;
        }

    public List<Internacao> listarPorPaciente(int idPaciente) throws SQLException {
        List<Internacao> internacoes = new ArrayList<>();
        String sql = "Select * from internacao where id_paciente = ? order by data_entrada";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, idPaciente);
                try(ResultSet rs = stmt.executeQuery()){
                    while (rs.next()) {
                        Internacao i = new Internacao(
                            rs.getInt("id_internacao"),
                            rs.getInt("id_paciente"),
                            rs.getInt("id_medico"),
                            rs.getInt("id_leito"),
                            rs.getDate("data_entrada").toLocalDate(),
                            rs.getDate("data_alta") != null ? rs.getDate("data_alta").toLocalDate() : null
                        );
                        internacoes.add(i);
                    }
                }
            }
        return internacoes;
    }

    public Internacao buscarAtivaPorPaciente(int idPaciente) throws SQLException{
        String sql = "Select * from internacao where id_paciente = ? and data_alta is null";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, idPaciente);
                try(ResultSet rs = stmt.executeQuery()){
                    if (rs.next()) {
                        return new Internacao(
                            rs.getInt("id_internacao"),
                            rs.getInt("id_paciente"),
                            rs.getInt("id_medico"),
                            rs.getInt("id_leito"),
                            rs.getDate("data_entrada").toLocalDate(),
                            rs.getDate("data_alta") != null ? rs.getDate("data_alta").toLocalDate() : null
                        );
                        }
                    }
                }
            return null;
        }

    // U - CRUD (Update)
    public boolean atualizarRegistro(Internacao internacao) throws SQLException{
        String sql = "UPDATE internacao set id_paciente = ?, id_medico = ?, id_leito = ? where id_internacao = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1,internacao.getId_paciente());
                stmt.setInt(2,internacao.getId_medico());
                stmt.setInt(3,internacao.getId_leito());
                stmt.setInt(4,internacao.getId());

                return stmt.executeUpdate() > 0;
        }

    }

    // U - CRUD (Update) - Alta
    public boolean atualizarRegistroAlta(Internacao internacao) throws SQLException{
        String sql = "UPDATE internacao set data_alta = ? where id_internacao = ?";

        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setDate(1,java.sql.Date.valueOf(internacao.getDataAlta()));
                stmt.setInt(2,internacao.getId());

                return stmt.executeUpdate() > 0;
        }

    }

    // D - CRUD (Delete)
    public boolean excluir(int id) throws SQLException{
        String sql = "DELETE FROM internacao where id_internacao = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
                stmt.setInt(1, id);
                return stmt.executeUpdate()> 0;
        } 
    }      

}
