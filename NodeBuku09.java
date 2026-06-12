public class NodeBuku09 {
    buku09 data;  // Menyimpan objek buku yang akan ditematkan pada node.
    NodeBuku09 left;  // Pointer yang menunjuk ke child (anak) sebelah kiri. 
    // Pada BST, node di sebelah kiri memiliki kodeBuku yang lebih kecil daripada node saat ini.
    NodeBuku09 right;  // Pointer yang menunjuk ke child (anak) sebelah kanan.
    // Pada BST, node di sebelah kanan memiliki kodeBuku yang lebih besar daripada node saat ini.

    public NodeBuku09() { // Constructor ini membuat node kosong tanpa data, disediakan untuk melengkapi definisi class,
    // meskipun pada program ini lebih sering digunakan constructor yang menerima parameter data.
    }
    public NodeBuku09(buku09 data) { // Constructor berparameter yang digunakan untuk membuat node baru sekaligus mengisi data buku.
        this.data = data;  // Menyimpan objek buku yang diterima ke dalam  atribut data milik node.
        left = null;  // Saat node pertama kali dibuat, node belum memiliki anak kiri sehingga pointer left diatur bernilai null.
        right = null; // Saat node pertama kali dibuat, node juga belum memiliki anak kanan sehingga pointer right diatur bernilai null.
    }
}