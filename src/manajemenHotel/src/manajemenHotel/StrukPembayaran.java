package manajemenHotel;

public class StrukPembayaran {
    private String nomorInvoice;
    private double totalTagihan;
    private String statusPembayaran;

    public StrukPembayaran(String kodeReservasi, double totalTagihan) {
        this.nomorInvoice = "INV-" + kodeReservasi;
        this.totalTagihan = totalTagihan;
        this.statusPembayaran = "LUNAS";
    }

    public void tampilkanStruk() {
        System.out.println("| No. Invoice    : " + nomorInvoice + " [" + statusPembayaran + "]");
        System.out.println("| Total Tagihan  : Rp" + totalTagihan);
    }
}