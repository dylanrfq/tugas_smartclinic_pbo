package smartclinic.model;
import javafx.beans.property.*;

public class Pasien {
    private final IntegerProperty idPasien = new SimpleIntegerProperty();
    private final StringProperty nama = new SimpleStringProperty();
    private final IntegerProperty umur = new SimpleIntegerProperty();
    private final StringProperty gender = new SimpleStringProperty();
    private final StringProperty alamat = new SimpleStringProperty();
    private final StringProperty noHP = new SimpleStringProperty();

    public int getIdPasien() { return idPasien.get(); }
    public void setIdPasien(int id) { this.idPasien.set(id); }
    public String getNama() { return nama.get(); }
    public void setNama(String n) { this.nama.set(n); }
    public int getUmur() { return umur.get(); }
    public void setUmur(int u) { this.umur.set(u); }
    public String getGender() { return gender.get(); }
    public void setGender(String g) { this.gender.set(g); }
    public String getAlamat() { return alamat.get(); }
    public void setAlamat(String a) { this.alamat.set(a); }
    public String getNoHP() { return noHP.get(); }
    public void setNoHP(String n) { this.noHP.set(n); }
}