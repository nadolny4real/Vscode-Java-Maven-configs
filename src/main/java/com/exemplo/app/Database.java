package com.exemplo.app;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Exemplo simples de uso de SQLite com JDBC.
 * Demonstra também gravação/leitura de BigDecimal e java.time.
 */
public final class Database {

    private static final String DB_URL = "jdbc:sqlite:app.db";
    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private Database() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void init() throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS transacoes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    descricao TEXT NOT NULL,
                    valor TEXT NOT NULL,
                    criado_em TEXT NOT NULL
                )
                """;
        try (Connection conn = getConnection(); Statement st = conn.createStatement()) {
            st.execute(sql);
        }
    }

    public static long inserirTransacao(String descricao, BigDecimal valor, LocalDateTime criadoEm)
            throws SQLException {
        String sql = "INSERT INTO transacoes (descricao, valor, criado_em) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, descricao);
            ps.setString(2, valor.toPlainString()); // BigDecimal armazenado como TEXT para preservar precisão
            ps.setString(3, criadoEm.format(TS_FMT)); // java.time formatado em ISO
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getLong(1);
                }
            }
        }
        return -1;
    }

    public static String smokeTest() throws SQLException {
        init();
        long id = inserirTransacao("Teste", new BigDecimal("123.45"), LocalDateTime.now());

        String sql = "SELECT id, descricao, valor, criado_em FROM transacoes ORDER BY id DESC LIMIT 1";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                long rid = rs.getLong("id");
                String descricao = rs.getString("descricao");
                BigDecimal valor = new BigDecimal(rs.getString("valor")); // volta como BigDecimal exato
                LocalDateTime criadoEm = LocalDateTime.parse(rs.getString("criado_em"), TS_FMT);
                return "OK (id=" + rid + ", desc=" + descricao + ", valor=" + valor.toPlainString()
                        + ", criadoEm=" + criadoEm.format(TS_FMT) + ", insertId=" + id + ")";
            }
        }
        return "OK, mas nenhum registro encontrado.";
    }
}
