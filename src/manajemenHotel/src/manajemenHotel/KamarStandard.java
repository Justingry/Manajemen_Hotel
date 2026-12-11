package manajemenHotel;

public class KamarStandard extends Kamar {
    public KamarStandard(String NomorKamar, String JenisKasur) {
        super(NomorKamar, "Standard", JenisKasur, 350000.0, "AC, TV, Kasur, Kamar Mandi");
    }

    @Override
    public void tampilkanFasilitas() {
        super.tampilkanFasilitas();
        System.out.println("    Layanan Ekstra: Akses Wi-Fi Standar & Air Mineral Harian\n");
    }
}