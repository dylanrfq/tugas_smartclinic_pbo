package smartclinic.controller;
import smartclinic.dao.PasienDAO;
import smartclinic.model.Pasien;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PasienController {
    @FXML private TableView<Pasien> tablePasien;
    @FXML private TableColumn<Pasien, Integer> colId;
    @FXML private TableColumn<Pasien, String> colNama;
    
    private PasienDAO dao = new PasienDAO();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idPasien"));
        colNama.setCellValueFactory(new PropertyValueFactory<>("nama"));
        tablePasien.setItems(dao.getAllPasien());
    }
}