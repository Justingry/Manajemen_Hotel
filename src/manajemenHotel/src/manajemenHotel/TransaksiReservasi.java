package manajemenHotel;

public interface TransaksiReservasi {
    void prosesReservasi() throws KamarTidakTersediaException;
    double hitungTotalBiaya();
    void cetakStrukReservasi();
}