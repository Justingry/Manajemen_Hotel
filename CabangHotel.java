package manajemenHotel;

import java.util.ArrayList;
import java.util.List;

public class CabangHotel {
    private String namaCabang;
    private List<Kamar> daftarKamar = new ArrayList<>();

    public CabangHotel(String namaCabang) {
        this.namaCabang = namaCabang;
    }

    public void tambahKamar(Kamar kamar) {
        daftarKamar.add(kamar);
    }

    public List<Kamar> getDaftarKamar() {
        return daftarKamar;
    }

    public String getNamaCabang() {
        return namaCabang;
    }
}