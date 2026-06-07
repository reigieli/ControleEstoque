package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.security.MessageDigest;

public class Conexao {

public static Connection conectar() {
    try {
        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/controle_estoque",
                "root",
                "Dur@n9208"
        );
        System.out.println("Conectado com sucesso!");
        return conn;
    } catch (Exception e) {
        System.out.println("Erro ao conectar: " + e);
        return null;
    }
}

public class Seguranca {
    public static String criptografar(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] array = md.digest(senha.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : array) {
                sb.append(Integer.toHexString((b & 0xFF) | 0x100).substring(1, 3));
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
}