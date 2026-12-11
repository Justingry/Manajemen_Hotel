package manajemenHotel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.UUID;

public class Main {
    static CabangHotel cabangHotel = new CabangHotel("Hotel Grand Nusantara - Pusat");

    static List<TransaksiReservasi> daftarReservasi = new ArrayList<>();
    static Set<String> daftarNikTamu = new HashSet<>();
    static Map<String, Kamar> petaKamar = new HashMap<>();
    static Map<String, Double> petaTarifTipe = new HashMap<>();

    static Resepsionis resepsionis = new Resepsionis("Andi");
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        inisialisasiData();

        boolean isRunning = true;
        while (isRunning) {
            try {
                System.out.println("\n==========================================");
                System.out.println("| " + cabangHotel.getNamaCabang().toUpperCase() + " |");
                System.out.println("==========================================");
                System.out.println("1. Login Customer");
                System.out.println("2. Login Admin");
                System.out.println("3. Keluar");
                System.out.print("Pilihan: ");

                int pilihan = input.nextInt();
                input.nextLine();

                if (pilihan == 1) {
                    menuCustomer();
                } else if (pilihan == 2) {
                    menuAdmin();
                } else if (pilihan == 3) {
                    isRunning = false;
                    System.out.println("\nTerima kasih telah menggunakan sistem.");
                } else {
                    throw new InputTidakValidException("Pilihan menu hanya 1, 2, atau 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Input harus berupa angka.");
                input.nextLine();
            } catch (InputTidakValidException e) {
                System.out.println("\n[ERROR VALIDASI] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR] Terjadi kesalahan: " + e.getMessage());
            }
        }
    }

    static void inisialisasiData() {
        Kamar[] dataAwal = {
            new KamarStandard("101", "2 orang"),
            new KamarStandard("102", "2 orang"),
            new KamarStandard("103", "2 orang"),
            new KamarDeluxe("201", "2 orang"),
            new KamarDeluxe("202", "2 orang"),
            new KamarDeluxe("203", "2 orang"),
            new KamarSuite("301", "4 orang"),
            new KamarSuite("302", "4 orang"),
            new KamarSuite("303", "4 orang"),
            new KamarPresidential("401", "6 orang"),
            new KamarPresidential("402", "6 orang"),
            new KamarPresidential("403", "6 orang"),
        };

        for (Kamar k : dataAwal) {
            cabangHotel.tambahKamar(k);
            petaKamar.put(k.getNomorKamar(), k);
            petaTarifTipe.put(k.getTipeKamar(), k.getHargaPerMalam());
        }
    }

    static void menuCustomer() {
        while (true) {
            try {
                System.out.println("\n--- MENU CUSTOMER ---");
                System.out.println("1. Lihat Kamar Tersedia");
                System.out.println("2. Pesan Kamar");
                System.out.println("3. Kembali");
                System.out.print("Pilih: ");
                int pil = input.nextInt();
                input.nextLine();

                if (pil == 1) {
                    if (!cabangHotel.getDaftarKamar().isEmpty()) {
                        System.out.println("\n[ INFORMASI HOTEL ]");
                        cabangHotel.getDaftarKamar().get(0).tampilkanHotel();
                        System.out.println();
                    }

                    List<String> tipeTersedia = new ArrayList<>();
                    for (Kamar k : cabangHotel.getDaftarKamar()) {
                        if (k.isTersedia()) {
                            k.tampilkanFasilitas();
                            if (!tipeTersedia.contains(k.getTipeKamar())) {
                                tipeTersedia.add(k.getTipeKamar());
                            }
                        }
                    }
                    if (tipeTersedia.isEmpty()) {
                        System.out.println("Maaf, seluruh kamar saat ini sudah dipesan.");
                    } else {
                        Collections.sort(tipeTersedia);
                        System.out.println("Kategori Tipe Tersedia (Terurut A-Z): " + tipeTersedia);
                    }
                } else if (pil == 2) {
                    System.out.print("Nomor Kamar yang dipesan: ");
                    String noKamar = input.nextLine().trim();

                    if (!petaKamar.containsKey(noKamar)) {
                        throw new InputTidakValidException("Nomor kamar '" + noKamar + "' tidak ditemukan dalam sistem.");
                    }
                    Kamar kamarDipilih = petaKamar.get(noKamar);

                    if (!kamarDipilih.isTersedia()) {
                        throw new KamarTidakTersediaException("Kamar " + kamarDipilih.getNomorKamar() + " (" + kamarDipilih.getTipeKamar() + ") sudah dipesan!");
                    }

                    System.out.print("NIK Tamu: ");
                    String nik = input.nextLine().trim();
                    System.out.print("Nama Tamu: ");
                    String namaTamu = input.nextLine().trim();
                    if (nik.isEmpty() || namaTamu.isEmpty()) {
                        throw new InputTidakValidException("NIK dan Nama Tamu wajib diisi.");
                    }

                    System.out.print("Tanggal Check-In (DD/MM/YYYY): ");
                    String tglIn = input.nextLine().trim();
                    System.out.print("Tanggal Check-Out (DD/MM/YYYY): ");
                    String tglOut = input.nextLine().trim();
                    if (tglIn.isEmpty() || tglOut.isEmpty()) {
                        throw new InputTidakValidException("Tanggal Check-In dan Check-Out tidak boleh kosong.");
                    }

                    System.out.print("Lama Menginap (Malam): ");
                    int lama = input.nextInt();
                    input.nextLine();
                    if (lama <= 0) {
                        throw new InputTidakValidException("Lama menginap minimal 1 malam.");
                    }

                    System.out.print("Apakah punya diskon promo? (y/n): ");
                    String punyaDiskon = input.nextLine().trim();

                    Tamu tamu = new Tamu(nik, namaTamu);
                    resepsionis.layaniPemesanan(tamu, kamarDipilih);

                    String kodeRes = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
                    TransaksiReservasi res;

                    if (punyaDiskon.equalsIgnoreCase("y")) {
                        System.out.print("Masukkan Persentase Diskon (1-100): ");
                        double diskon = input.nextDouble();
                        input.nextLine();
                        if (diskon <= 0 || diskon > 100) {
                            throw new InputTidakValidException("Persentase diskon harus antara 1 sampai 100.");
                        }
                        res = new Reservasi(kodeRes, tamu, kamarDipilih, tglIn, tglOut, lama, diskon);
                    } else if (punyaDiskon.equalsIgnoreCase("n")) {
                        res = new Reservasi(kodeRes, tamu, kamarDipilih, tglIn, tglOut, lama);
                    } else {
                        throw new InputTidakValidException("Pilihan promo hanya 'y' atau 'n'.");
                    }

                    res.prosesReservasi();

                    daftarReservasi.add(res);
                    daftarNikTamu.add(nik);

                } else if (pil == 3) {
                    break;
                } else {
                    throw new InputTidakValidException("Pilihan menu Customer hanya 1, 2, atau 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Masukkan data angka yang valid.");
                input.nextLine();
            } catch (KamarTidakTersediaException e) {
                System.out.println("\n[ERROR RESERVASI] " + e.getMessage());
            } catch (InputTidakValidException e) {
                System.out.println("\n[ERROR VALIDASI] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR] " + e.getMessage());
            } finally {
                System.out.println("Selesai memproses sesi Customer.");
            }
        }
    }

    static void menuAdmin() {
        while (true) {
            try {
                System.out.println("\n--- MENU ADMIN ---");
                System.out.println("1. Rekap Data Reservasi & Tamu Unik");
                System.out.println("2. Lihat Semua Kamar");
                System.out.println("3. Edit Fasilitas Kamar");
                System.out.println("4. Ubah Harga Kamar");
                System.out.println("5. Kembali");
                System.out.print("Pilih: ");
                int pil = input.nextInt();
                input.nextLine();

                if (pil == 1) {
                    System.out.println("\n[ DATA RESERVASI ]");
                    if (daftarReservasi.isEmpty()) {
                        System.out.println("Belum ada data reservasi.");
                    } else {
                        for (TransaksiReservasi r : daftarReservasi) {
                            r.cetakStrukReservasi();
                            if (r instanceof Hotel) {
                                ((Hotel) r).tampilkanLayananUtama();
                            }
                        }
                    }
                    System.out.println("Total Reservasi Aktif       : " + Reservasi.getJumlahReservasi());
                    System.out.println("Total Tamu Unik (HashSet)   : " + daftarNikTamu.size());
                } else if (pil == 2) {
                    for (Kamar k : cabangHotel.getDaftarKamar()) {
                        k.tampilkanFasilitas();
                    }
                    System.out.println("Kamar Tersedia Saat Ini: " + Kamar.getTotalKamar());
                } else if (pil == 3) {
                    System.out.print("Masukkan Nomor Kamar: ");
                    String no = input.nextLine().trim();

                    if (!petaKamar.containsKey(no)) {
                        throw new InputTidakValidException("Nomor kamar '" + no + "' tidak ditemukan.");
                    }
                    Kamar k = petaKamar.get(no);

                    System.out.print("Fasilitas Baru: ");
                    String fasBaru = input.nextLine().trim();
                    if (fasBaru.isEmpty()) {
                        throw new InputTidakValidException("Deskripsi fasilitas tidak boleh kosong.");
                    }
                    k.setFasilitas(fasBaru);
                    System.out.println("Fasilitas kamar " + no + " berhasil diperbarui.");
                } else if (pil == 4) {
                    System.out.println("\nDaftar Tarif Tipe Kamar Saat Ini:");
                    for (String tipeKey : petaTarifTipe.keySet()) {
                        System.out.println("- " + tipeKey + " : Rp" + petaTarifTipe.get(tipeKey));
                    }

                    System.out.print("\nMasukkan Tipe Kamar (Standard/Deluxe/Suite/Presidential/KamarKu): ");
                    String tipe = input.nextLine().trim();
                    System.out.print("Harga Baru per Malam: ");
                    double harga = input.nextDouble();
                    input.nextLine();

                    boolean tipeDitemukan = false;
                    String tipeAsli = "";
                    for (Kamar k : cabangHotel.getDaftarKamar()) {
                        if (k.getTipeKamar().equalsIgnoreCase(tipe)) {
                            k.setHargaPerMalam(harga);
                            tipeDitemukan = true;
                            tipeAsli = k.getTipeKamar();
                        }
                    }
                    if (!tipeDitemukan) {
                        throw new InputTidakValidException("Tipe kamar '" + tipe + "' tidak ditemukan.");
                    }
                    petaTarifTipe.put(tipeAsli, harga);
                    System.out.println("Harga untuk tipe " + tipeAsli + " berhasil diperbarui.");
                } else if (pil == 5) {
                    break;
                } else {
                    throw new InputTidakValidException("Pilihan menu Admin hanya 1 sampai 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Masukkan pilihan atau nominal berupa angka.");
                input.nextLine();
            } catch (InputTidakValidException e) {
                System.out.println("\n[ERROR VALIDASI] " + e.getMessage());
            } catch (Exception e) {
                System.out.println("\n[ERROR] " + e.getMessage());
            } finally {
                System.out.println("Selesai memproses sesi Admin.");
            }
        }
    }
}