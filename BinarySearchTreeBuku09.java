public class BinarySearchTreeBuku09 {
    NodeBuku09 root;  // Root merupakan node paling atas pada Binary Search Tree.
     // Seluruh proses pencarian, penambahan, dan traversal selalu dimulai dari node root.

    public BinarySearchTreeBuku09() { // Constructor untuk membuat tree kosong. 
        root = null; // Saat tree pertama kali dibuat, root belum menunjuk ke node mana pun sehingga bernilai null.
    }
    boolean isEmpty() {  // Method untuk mengecek apakah tree masih kosong.
        return root == null; // Jika root bernilai null berarti belum ada node yang tersimpan di dalam tree.
    }
    void add(buku09 data) { // Method add() digunakan untuk menambahkan data buku ke dalam Binary Search Tree 
        NodeBuku09 newNode = new NodeBuku09(data); // Membuat node baru yang berisi data buku yang akan dimasukkan ke tree.
        if (isEmpty()) {  // Jika tree masih kosong maka node baru
            root = newNode; // langsung dijadikan root.
        } else {
            NodeBuku09 current = root; // Current digunakan untuk menelusuri tree.
            NodeBuku09 parent = null; // Parent menyimpan node induk dari current.
            while (true) {
                parent = current; // Simpan posisi current sebagai parent.
                if (data.kodeBuku.compareTo(current.data.kodeBuku) < 0) {  // Membandingkan kode buku baru dengan  kode buku pada node saat ini.
                // Jika hasil compareTo() negatif, berarti data baru lebih kecil sehingga harus ditempatkan di subtree kiri.
                    current = current.left;
                    if (current == null) { // Jika posisi kiri kosong,  node baru ditempatkan di sana.
                        parent.left = newNode;
                        return;
                    }
                } else {
                    current = current.right;  // Jika hasil compareTo() tidak negatif,  data ditempatkan ke subtree kanan.
                    if (current == null) { 
                        parent.right = newNode;
                        return;
                    }
                }
            }
        }
    }
    boolean find(String kodeBuku) { // Method find() digunakan untuk mencari apakah suatu kode buku terdapat di dalam BST.
        boolean result = false; // Variabel penanda hasil pencarian.
        NodeBuku09 current = root; // Pencarian selalu dimulai dari root.

        while (current != null) {// Selama masih ada node yang diperiksa.
            if (current.data.kodeBuku.equals(kodeBuku)) { // Jika kode buku ditemukan.
                result = true;
                break;
            } else if (kodeBuku.compareTo(current.data.kodeBuku) < 0) { // Jika kode yang dicari lebih kecil, pencarian dilanjutkan ke subtree kiri.
                current = current.left;
            } else { // Jika lebih besar, pencarian dilanjutkan ke subtree kanan.
                current = current.right;
            }
        }
        return result; // Mengembalikan hasil pencarian.
    }
    void traverseInOrder(NodeBuku09 node) { // Traversal InOrder menggunakan urutan: left - root - right. 
        if (node != null) {
            traverseInOrder(node.left);// Kunjungi subtree kiri terlebih dahulu.
            node.data.tampilInformasi(); // Tampilkan data node saat ini.
            traverseInOrder(node.right); // Kunjungi subtree kanan.
        }
    }
    void traversePreOrder(NodeBuku09 node) { // Traversal PreOrder menggunakan urutan: root - left - right
        if (node != null) {
            node.data.tampilInformasi();  // Tampilkan data root terlebih dahulu.
            traversePreOrder(node.left); // Traversal subtree kiri.
            traversePreOrder(node.right); // Traversal subtree kanan.
        }
    }
    int hitungJumlahBuku(NodeBuku09 node) { // Method rekursif untuk menghitung jumlah seluruh node yang ada pada tree.
        if (node == null) {  // Basis rekursi. Jika node kosong maka jumlahnya 0.
            return 0;
        }
        return 1 + hitungJumlahBuku(node.left) // Menghitung: 1 untuk node saat ini, + jumlah node subtree kiri, + jumlah node subtree kanan 
                 + hitungJumlahBuku(node.right);
    }
    buku09 cariBukuTertua(NodeBuku09 node) { // Method rekursif untuk mencari buku dengan tahun terbit paling lama
        if (node == null) { // Basis rekursi. Jika node kosong maka tidak ada data.
            return null;
        }
        buku09 tertua = node.data;  // Asumsikan data pada node saat ini,  adalah buku tertua sementara.
        buku09 kiri = cariBukuTertua(node.left); // Cari buku tertua pada subtree kiri.
        buku09 kanan = cariBukuTertua(node.right);  // Cari buku tertua pada subtree kanan.
        if (kiri != null && kiri.tahunTerbit < tertua.tahunTerbit) { // Jika ditemukan buku di subtree kiri dengan tahun lebih kecil, jadikan sebagai buku tertua.
            tertua = kiri;
        }
        if (kanan != null && kanan.tahunTerbit < tertua.tahunTerbit) {  // Jika ditemukan buku di subtree kanan dengan tahun lebih kecil, jadikan sebagai buku tertua.
            tertua = kanan;
        }
        return tertua; // Mengembalikan buku tertua yang ditemukan.
    }
}