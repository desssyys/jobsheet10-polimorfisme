import java.util.ArrayList;

public class Demo {
    public static void main(String[] args) {
        // Objek
        Dosen dosen1 = new Dosen("19940201", "Widia, S.Kom. M.Kom", "199402");
        TenagaKependidikan tendik1 = new TenagaKependidikan("19750301", "Aida, A.Md.", "Tenaga Administrasi");

        // --- Eksperimen Upcasting dan Downcasting (Tahap 2.4) ---
        
        // Upcasting (Pegawai pegawail = dosen1;)
        Pegawai pegawai1 = dosen1;
        
        System.out.println("--- Hasil Upcasting dan Downcasting (Tahap 2.4) ---");
        System.out.println(pegawai1.nip);
        System.out.println(pegawai1.nama);
        pegawai1.displayInfo(); // Output: NIP, Nama, dan NIDN Dosen (karena overriding)
        
        // Percobaan Downcasting (dari Dosen ke TenagaKependidikan) -> Runtime Error: ClassCastException
        // TenagaKependidikan test = (TenagaKependidikan) pegawai1; 

        // Downcasting yang berhasil (dari Pegawai kembali ke Dosen)
        Dosen newDosen = (Dosen) pegawai1;
        System.out.println("\n--- Hasil Downcasting Dosen (Tahap 2.4.13) ---");
        System.out.println(newDosen.nama);
        System.out.println(newDosen.nidn);
        newDosen.mengajar();

        // --- Eksperimen Polymorphic Arguments (Tahap 2.5) ---
        System.out.println("\n--- Hasil Polymorphic Arguments (Tahap 2.5) ---");
        train(dosen1);
        train(tendik1);
    }

    // Method train() untuk Polymorphic Arguments
    public static void train(Pegawai pegawai) {
        pegawai.displayInfo();
        System.out.println("Mengenalkan lingkungan kampus");
        System.out.println("Menginfokan SOP/Juknis");

        // Menggunakan instanceOf untuk pengecekan sebelum Downcasting / proses khusus
        if (pegawai instanceof Dosen) {
            System.out.println("Memberikan pelatihan pedagogik");
        }
        System.out.println("------------------------------------");
    }
}