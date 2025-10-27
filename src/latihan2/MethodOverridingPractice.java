package latihan2;

public class MethodOverridingPractice {
    private static Dosen clone;

    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Method Overriding
         */

        // ===== BASIC METHOD OVERRIDING =====
        System.out.println("=== BASIC METHOD OVERRIDING ===");

        // Latihan 1: Override method toString()
        Mahasiswa mhs = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        System.out.println(mhs); // otomatis panggil toString()

        // Latihan 2: Override method equals()
        Mahasiswa m1 = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);
        Mahasiswa m2 = new Mahasiswa("2024001", "Budi", "Informatika", 3.75);

        System.out.println("m1.equals(m2): " + m1.equals(m2));
        System.out.println("m1 == m2: " + (m1 == m2));

        // ===== OVERRIDING WITH SUPER =====
        System.out.println("\n=== OVERRIDING WITH SUPER ===");

        Dosen dsn = new Dosen("198901001", "Dr. Sarah", "Informatika", "PBO", 10);
        dsn.displayInfo();

        // Latihan 4: Chain of overriding
        System.out.println("\n--- Chain of Overriding ---");
        DosenProfessor dp = new DosenProfessor("198901002", "Prof. Daniel", "Informatika", "AI", 15);
        dp.displayInfo();

        // ===== COVARIANT RETURN TYPES =====
        System.out.println("\n=== COVARIANT RETURN TYPES ===");

        Dosen original = new Dosen("198901003", "Dr. Lina", "Informatika", "Java", 8);
        Dosen cloned = original.clone(); // covariant return type
        System.out.println("Clone berhasil dengan type yang lebih spesifik");
        System.out.println("original != clone : " + (original != cloned));
        System.out.println("original.equals(clone): " + original.equals(clone));

        // ===== OVERRIDING RULES =====
        System.out.println("\n=== OVERRIDING RULES ===");
        System.out.println("Widening access modifier: ALLOWED");
        System.out.println("Narrowing access modifier: COMPILE ERROR");
        System.out.println("Same return type: VALID");
        System.out.println("Covariant return type: VALID");
        System.out.println("Unrelated return type: COMPILE ERROR");
        System.out.println("Cannot override final method: COMPILE ERROR");
    }
}

/* ===============================
   KELAS-KELAS UNTUK LATIHAN
   =============================== */

class Mahasiswa {
    private String nim;
    private String nama;
    private String jurusan;
    private double ipk;

    public Mahasiswa(String nim, String nama, String jurusan, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    @Override
    public String toString() {
        return "Mahasiswa{nim='" + nim + "', nama='" + nama + "', jurusan='" + jurusan + "', ipk=" + ipk + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Mahasiswa m = (Mahasiswa) obj;
        return nim.equals(m.nim);
    }
}

class Pegawai {
    protected String nip;
    protected String nama;
    protected String jurusan;

    public Pegawai(String nip, String nama, String jurusan) {
        System.out.println("Pegawai constructor called");
        this.nip = nip;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    public void displayInfo() {
        System.out.println("=== Info Pegawai ===");
        System.out.println("NIP: " + nip);
        System.out.println("Nama: " + nama);
        System.out.println("Jurusan: " + jurusan);
    }

    public Pegawai clone() {
        return new Pegawai(nip, nama, jurusan);
    }

    protected void exampleProtectedMethod() {}
}

class Dosen extends Pegawai {
    protected String mataKuliah;
    protected int pengalamanMengajar;

    public Dosen(String nip, String nama, String jurusan, String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan);
        System.out.println("Dosen constructor called");
        this.mataKuliah = mataKuliah;
        this.pengalamanMengajar = pengalamanMengajar;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Mata Kuliah: " + mataKuliah);
        System.out.println("Pengalaman: " + pengalamanMengajar + " tahun");
    }

    @Override
    public Dosen clone() { // Covariant return type
        return new Dosen(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Dosen)) return false;
        Dosen d = (Dosen) obj;
        return nip.equals(d.nip);
    }

    @Override
    public void exampleProtectedMethod() {
        // Access modifier lebih luas (protected -> public)
    }
}

class DosenProfessor extends Dosen {
    public DosenProfessor(String nip, String nama, String jurusan, String mataKuliah, int pengalamanMengajar) {
        super(nip, nama, jurusan, mataKuliah, pengalamanMengajar);
        System.out.println("DosenProfessor constructor called");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gelar: Profesor");
    }
}

