package manajemenHotel;

public class KamarSuperBanget extends Kamar {
    private String ruangTamu = "RuangTamu";
    private String balkon = "balkon";
    private String wifi = "Wifi";

    public KamarSuperBanget(String nomorKamar, String jenisKasur) {

        super(nomorKamar, "SuperBanget", jenisKasur, 800000, "Ac, Wifi, tv, kasur");
        setFasilitas(getFasilitas() + ", " + wifi + ", " + balkon + ", " + ruangTamu);
    }
}