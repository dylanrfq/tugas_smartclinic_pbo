package smartclinic.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/smart_clinic";
    private static final String ROOT_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            if (e.getErrorCode() == 1049) {
                return createDatabaseAndConnect();
            }
            e.printStackTrace();
            return null;
        }
    }

    private static Connection createDatabaseAndConnect() {
        try (Connection rootConn = DriverManager.getConnection(ROOT_URL, USER, PASS);
             Statement st = rootConn.createStatement()) {
            st.executeUpdate("CREATE DATABASE IF NOT EXISTS smart_clinic");
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            try (Statement st = conn.createStatement()) {
                st.executeUpdate("CREATE TABLE IF NOT EXISTS pasien ("
                        + "id_pasien INT AUTO_INCREMENT PRIMARY KEY,"
                        + "nama VARCHAR(100),"
                        + "umur INT,"
                        + "gender VARCHAR(20),"
                        + "alamat TEXT,"
                        + "no_hp VARCHAR(20),"
                        + "tekanan_darah DOUBLE,"
                        + "gula_darah DOUBLE"
                        + ")");

                ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM pasien");
                if (rs.next() && rs.getInt(1) == 0) {
                    st.executeUpdate("INSERT INTO pasien (nama, umur, gender, alamat, no_hp, tekanan_darah, gula_darah) VALUES ('Siti', 25, 'Perempuan', 'Semarang', '081234567', 120, 90), ('Ahmad', 40, 'Laki-laki', 'Kendal', '089999999', 150, 250)");
                }
            }
            return conn;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}