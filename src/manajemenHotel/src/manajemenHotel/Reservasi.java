package manajemenHotel;

public class Reservasi extends Hotel implements TransaksiReservasi {
    private String kodeReservasi;
    private Tamu tamu;
    private Kamar kamar;
    private String tglCheckIn;
    private String tglCheckOut;
    private int lamaMenginap;
    private double diskonPersen;
    private StrukPembayaran struk;
    private static int jumlahReservasi = 0;

    public Reservasi(String kodeReservasi, Tamu tamu, Kamar kamar, String tglCheckIn, String tglCheckOut, int lamaMenginap) {
        this(kodeReservasi, tamu, kamar, tglCheckIn, tglCheckOut, lamaMenginap, 0.0);
    }

    public Reservasi(String kodeReservasi, Tamu tamu, Kamar kamar, String tglCheckIn, String tglCheckOut, int lamaMenginap, double diskonPersen) {
        super("Hotel Grand Nusantara", "Jl. Merdeka No. 10", "Layanan Reservasi Kamar");
        this.kodeReservasi = kodeReservasi;
        this.tamu = tamu;
        this.kamar = kamar;
        this.tglCheckIn = tglCheckIn;
        this.tglCheckOut = tglCheckOut;
        this.lamaMenginap = lamaMenginap;
        this.diskonPersen = diskonPersen;
        this.struk = new StrukPembayaran(kodeReservasi, hitungTotalBiaya());
    }

    @Override
    public void prosesReservasi() throws KamarTidakTersediaException {
        if (!kamar.isTersedia()) {
            throw new KamarTidakTersediaException(
                "Kamar " + kamar.getNomorKamar() + " (" + kamar.getTipeKamar() + ") sudah dipesan!"
            );
        }
        kamar.setTersedia(false);
        jumlahReservasi++;
        System.out.println("\n[SUKSES] Reservasi berhasil diproses!");
        cetakStrukReservasi();
    }

    @Override
    public double hitungTotalBiaya() {
        return hitungTotalBiaya(this.diskonPersen);
    }

    public double hitungTotalBiaya(double diskonPersen) {
        double totalAwal = kamar.getHargaPerMalam() * lamaMenginap;
        return totalAwal - (totalAwal * (diskonPersen / 100.0));
    }

    @Override
    public void cetakStrukReservasi() {
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("| KODE RESERVASI : " + kodeReservasi);
        System.out.println("| Nama Tamu      : " + tamu.getNama() + " (NIK: " + tamu.getNik() + ")");
        System.out.println("| No. Kamar      : " + kamar.getNomorKamar() + " (" + kamar.getTipeKamar() + ")");
        System.out.println("| Check-In/Out   : " + tglCheckIn + " s/d " + tglCheckOut + " (" + lamaMenginap + " malam)");
        System.out.println("| Diskon Promo   : " + diskonPersen + "%");
        struk.tampilkanStruk();
        System.out.println("--------------------------------------------------------------------------------");
    }

    @Override
    public void tampilkanLayananUtama() {
        System.out.println("Fokus Layanan: Pemrosesan transaksi dan administrasi reservasi tamu.");
    }

    public static int getJumlahReservasi() {
        return jumlahReservasi;
    }
}