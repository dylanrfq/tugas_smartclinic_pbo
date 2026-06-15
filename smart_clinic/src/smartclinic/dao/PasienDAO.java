package smartclinic.dao;
import smartclinic.database.DBConnection;
import smartclinic.model.Pasien;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class PasienDAO {
    public ObservableList<Pasien> getAllPasien() {
        ObservableList<Pasien> list = FXCollections.observableArrayList();
        try (Connection conn = DBConnection.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM pasien")) {
            while (rs.next()) {
                Pasien p = new Pasien();
                p.setIdPasien(rs.getInt("id_pasien"));
                p.setNama(rs.getString("nama"));
                p.setUmur(rs.getInt("umur"));
                p.setGender(rs.getString("gender"));
                p.setAlamat(rs.getString("alamat"));
                p.setNoHP(rs.getString("no_hp"));
                list.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}