import java.util.*;

// =======================
// Class Pasien
// =======================
class Pasien {
    private String nama;

    public Pasien(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
}

// =======================
// Class Dokter (Association ke Pasien)
// =======================
class Dokter {
    private String nama;

    public Dokter(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    // Association
    public void periksaPasien(Pasien p) {
        System.out.println("Dokter " + nama + " sedang memeriksa pasien " + p.getNama());
    }
}

// =======================
// Class Ruangan (Composition)
// =======================
class Ruangan {
    private int nomorRuangan;

    public Ruangan(int nomorRuangan) {
        this.nomorRuangan = nomorRuangan;
    }

    public int getNomorRuangan() {
        return nomorRuangan;
    }
}

// =======================
// Class Klinik
// Composition: List<Ruangan>
// Aggregation: List<Dokter>
// =======================
class Klinik {
    private List<Ruangan> daftarRuangan;
    private List<Dokter> daftarDokter;

    // Aggregation -> dokter dari luar
    public Klinik(List<Dokter> daftarDokter) {
        this.daftarDokter = daftarDokter;

        // Composition -> ruangan dibuat di dalam
        daftarRuangan = new ArrayList<>();
        daftarRuangan.add(new Ruangan(101));
        daftarRuangan.add(new Ruangan(102));
        daftarRuangan.add(new Ruangan(103));
    }

    public void tampilkanDokter() {
        System.out.println("Daftar Dokter:");
        for (Dokter d : daftarDokter) {
            System.out.println("- " + d.getNama());
        }
    }

    public void tampilkanRuangan() {
        System.out.println("\nDaftar Ruangan:");
        for (Ruangan r : daftarRuangan) {
            System.out.println("- Ruangan " + r.getNomorRuangan());
        }
    }
}

// =======================
// Class Main
// =======================
public class Main {
    public static void main(String[] args) {

        // Membuat objek Pasien
        Pasien p1 = new Pasien("Andi");

        // Membuat objek Dokter (dibuat di luar -> Aggregation)
        Dokter d1 = new Dokter("Dr. Budi");
        Dokter d2 = new Dokter("Dr. Siti");

        List<Dokter> daftarDokter = new ArrayList<>();
        daftarDokter.add(d1);
        daftarDokter.add(d2);

        // Membuat Klinik
        Klinik klinik = new Klinik(daftarDokter);

        // Menampilkan data
        klinik.tampilkanDokter();
        klinik.tampilkanRuangan();

        System.out.println();

        // Association Dokter & Pasien
        d1.periksaPasien(p1);
    }
}