package manajemenHotel;

public class Resepsionis {
    private String namaResepsionis;

    public Resepsionis(String namaResepsionis) {
        this.namaResepsionis = namaResepsionis;
    }

    // Association: berinteraksi dengan Tamu dan Kamar tanpa menyimpannya secara permanen
    public void layaniPemesanan(Tamu tamu, Kamar kamar) {
        System.out.println("[PETUGAS] Resepsionis " + namaResepsionis
                + " memverifikasi pesanan kamar " + kamar.getNomorKamar()
                + " untuk tamu " + tamu.getNama() + " (NIK: " + tamu.getNik() + ").");
    }
}