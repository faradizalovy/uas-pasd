public class buku09{
    String kodeBuku; //menyimpan kode unik buku yang nantinya digunakan 
    //serta sebagai kunci pengurutan pada Binary Search Tree (BST)
    String judul;  // Menyimpan judul buku
    String penulis;  // Menyimpan nama penulis buku
    int tahunTerbit; // Menyimpan tahun terbit buku.
    // Data ini akan digunakan pada algoritma pencarian buku tertua.

    public buku09(String kodeBuku, String judul, String penulis, int tahunTerbit) { // Constructor berparameter untuk menginisialisasi seluruh atribut objek buku saat objek dibuat
        this.kodeBuku = kodeBuku; // Mengisi atribut kodeBuku milik objek saat ini dengan nilai parameter kodeBuku yang dikirim ketika objek buku dibuat.
        // Kata kunci 'this' digunakan untuk membedakan atribut class dengan parameter constructor yang memiliki nama sama.
        this.judul = judul; // Mengisi atribut judul pada objek buku dengan nilai parameter judul yang diterima constructor.
        // Setelah baris ini dijalankan, objek akan menyimpan informasi judul buku sesuai data yang dimasukkan.
        this.penulis = penulis; // Mengisi atribut penulis pada objek buku dengan nama penulis yang diberikan melalui parameter constructor.
        // Nilai ini nantinya dapat ditampilkan melalui method tampilInformasi().
        this.tahunTerbit = tahunTerbit; // Mengisi atribut tahunTerbit pada objek buku dengan tahun terbit yang diberikan saat pembuatan objek.
        // Data ini akan digunakan oleh algoritma cariBukuTertua() untuk menentukan buku dengan tahun terbit paling lama (nilai tahun terkecil).
    }
    void tampilInformasi() { // Method untuk menampilkan seluruh informasi buku,  dipanggil saat traversal maupun saat menampilkan hasil pencarian buku tertua
        System.out.println("Kode Buku : " + kodeBuku);
        System.out.println("Judul     : " + judul);
        System.out.println("Penulis   : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }
}