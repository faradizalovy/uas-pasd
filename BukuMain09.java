public class BukuMain09 {
    public static void main(String[] args) {

        // Membuat objek Binary Search Tree yang akan digunakan
        // untuk menyimpan dan mengelola data buku.
        BinarySearchTreeBuku09 bst = new BinarySearchTreeBuku09();

        // Menambahkan data buku ke dalam BST menggunakan method add().
        // Setiap data akan ditempatkan secara otomatis sesuai aturan
        // Binary Search Tree berdasarkan kodeBuku.
        bst.add(new buku09("BK105", "Struktur Data", "Andi", 2020));
        bst.add(new buku09("BK102", "Algoritma Dasar", "Budi", 2019));
        bst.add(new buku09("BK108", "Basis Data", "Citra", 2021));
        bst.add(new buku09("BK101", "Pemrograman Java", "Dewi", 2018));
        bst.add(new buku09("BK104", "Sistem Operasi", "Eka", 2022));
        bst.add(new buku09("BK107", "Jaringan Komputer", "Fajar", 2017));

        // Menampilkan seluruh data buku menggunakan traversal InOrder.
        // Traversal ini mengunjungi node dengan urutan:
        // Left - Root - Right.
        // Karena menggunakan BST, hasil yang ditampilkan
        // akan terurut ascending berdasarkan kode buku.
        System.out.println("Data buku in-order:");
        bst.traverseInOrder(bst.root);

        // Menampilkan seluruh data buku menggunakan traversal PreOrder.
        // Traversal ini mengunjungi node dengan urutan:
        // Root - Left - Right.
        // Traversal ini menunjukkan struktur tree sesuai
        // urutan pembentukan BST.
        System.out.println("Data buku pre-order:");
        bst.traversePreOrder(bst.root);

        // Melakukan pencarian terhadap kode buku BK104.
        // Method find() akan mengembalikan nilai true
        // jika data ditemukan dan false jika tidak ditemukan.
        System.out.println("Pencarian BK104 : ");
        if (bst.find("BK104")) {
            System.out.println("Ditemukan");
        } else {
            System.out.println("Tidak ditemukan");
        }
        System.out.println();

        // Melakukan pencarian terhadap kode buku BK110.
        // Data ini tidak terdapat dalam BST sehingga
        // hasil yang diharapkan adalah tidak ditemukan.
        System.out.println("Pencarian BK110 : ");
        if (bst.find("BK110")) {
            System.out.println("Ditemukan");
        } else {
            System.out.println("Tidak ditemukan");
        }
        System.out.println();
        System.out.println("Jumlah buku : " + bst.hitungJumlahBuku(bst.root));
        System.out.println();
        System.out.println("Buku tertua : ");
        buku09 tertua = bst.cariBukuTertua(bst.root);
        tertua.tampilInformasi();
    }
}