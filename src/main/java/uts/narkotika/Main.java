package uts.narkotika;

import uts.narkotika.io.CsvPutusanParser;
import uts.narkotika.model.Putusan;
import uts.narkotika.service.PutusanService;
import uts.narkotika.struktur.AVLTree;
import uts.narkotika.struktur.ArrayStack;
import uts.narkotika.struktur.Graph;
import uts.narkotika.struktur.SinglyLinkedList;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedList<Putusan> data = new SinglyLinkedList<>();
        AVLTree<String> avlTree = new AVLTree<>();
        ArrayStack<String> auditLog = new ArrayStack<>();
        PutusanService service = new PutusanService();

        System.out.println("==================================================");
        System.out.println("   SISTEM MANAJEMEN PUTUSAN NARKOTIKA - PN BONTANG ");
        System.out.println("   Kelompok Bontang (Struktur Data & Algoritma)  ");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Import CSV");
            System.out.println("2. Tampilkan Semua Data (" + data.size() + " putusan)");
            System.out.println("3. Filter Berdasarkan Jenis Narkotika");
            System.out.println("4. Urutkan Pidana Terlama (Descending)");
            System.out.println("5. Statistik Rata-Rata Pidana");
            System.out.println("6. Cek Riwayat Audit Terakhir (Stack)");            
            System.out.println("7. Cek Status AVL Tree (Data CSV)");
            System.out.println("8. Analisis Graph Putusan (BFS, DFS & MST Prim)");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilihan = scanner.nextLine().trim();
            try {
                switch (pilihan) {
                    case "1":
                        System.out.print("Masukkan path file CSV (contoh: data/putusan_50.csv): ");
                        String path = scanner.nextLine().trim();
                        data = CsvPutusanParser.parseFile(path);
                        avlTree = new AVLTree<>();
                        for (int i = 0; i < data.size(); i++) {
                            avlTree.insert(data.get(i).toString());
                        }
                        auditLog.push("IMPORT: " + path + " (" + data.size() + " baris)");
                        System.out.println("Berhasil memuat " + data.size() + " putusan ke List dan AVL Tree.");
                        break;
                    case "2":
                        for (int i = 0; i < data.size(); i++) {
                            System.out.println((i + 1) + ". " + data.get(i));
                        }
                        auditLog.push("VIEW_ALL");
                        break;
                    case "3":
                        System.out.print("Jenis narkotika (misal Sabu/Ganja): ");
                        String jenis = scanner.nextLine().trim();
                        SinglyLinkedList<Putusan> filtered = service.filterByJenis(data, jenis);
                        for (int i = 0; i < filtered.size(); i++) {
                            System.out.println((i + 1) + ". " + filtered.get(i));
                        }
                        auditLog.push("FILTER_JENIS: " + jenis);
                        break;
                    case "4":
                        SinglyLinkedList<Putusan> sorted = service.sortByPidanaDesc(data);
                        for (int i = 0; i < sorted.size(); i++) {
                            System.out.println((i + 1) + ". " + sorted.get(i));
                        }
                        auditLog.push("SORT_PIDANA_DESC");
                        break;
                    case "5":
                        System.out.printf("Rata-rata pidana: %.2f bulan%n", service.hitungRataRataPidana(data));
                        auditLog.push("STATISTIK_RATA_RATA");
                        break;
                    case "6":
                        if (auditLog.isEmpty()) {
                            System.out.println("Belum ada aktivitas.");
                        } else {
                            System.out.println("Aktivitas terakhir: " + auditLog.peek());
                        }
                        break;
                   case "7":
                        System.out.println("Jumlah data di AVL Tree: " + data.size());
                        System.out.println("Tinggi AVL Tree: " + avlTree.getHeight());
                        System.out.println("Seimbang (Balanced): " + (avlTree.isBalanced() ? "Ya" : "Tidak"));
                        auditLog.push("CHECK_AVL_TREE");
                        break;
                    case "8":
                        if (data.size() == 0) {
                            System.out.println("Data masih kosong. Silakan pilih menu 1 (Import CSV) terlebih dahulu.");
                            break;
                        }
                        jalankanAnalisisGraph(data, scanner);
                        auditLog.push("ANALISIS_GRAPH (" + data.size() + " vertex)");
                        break;
                    case "0":
                        System.out.println("Keluar dari program.");
                        return;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }
    }

    private static void jalankanAnalisisGraph(SinglyLinkedList<Putusan> data, Scanner scanner) {
        int n = data.size();
        Graph g = new Graph(n);

        // Tambahkan vertex berdasarkan urutan putusan (P1..Pn)
        for (int i = 0; i < n; i++) {
            g.addVertex("P" + (i + 1));
        }

        // Hubungkan antar putusan dengan edge berbobot untuk simulasi relasi & optimasi MST
        for (int i = 0; i < n - 1; i++) {
            int bobotBerurutan = (i % 5) + 1;
            g.addEdge("P" + (i + 1), "P" + (i + 2), bobotBerurutan);

            // Tambah edge lintas untuk membentuk siklus agar MST Prim bisa memilih bobot minimum
            if (i + 2 < n) {
                int bobotLintas = ((i * 2) % 7) + 2;
                g.addEdge("P" + (i + 1), "P" + (i + 3), bobotLintas);
            }
        }

        System.out.print("Masukkan label vertex awal (default P1): ");
        String start = scanner.nextLine().trim().toUpperCase();
        if (start.isEmpty()) {
            start = "P1";
        }

        System.out.println("\n--- HASIL ANALISIS GRAPH PUTUSAN ---");
        System.out.println("Total Vertex : " + g.getVertexCount());
        System.out.println("Total Edge   : " + g.getEdgeCount());
        System.out.println("Invariant OK : " + g.validateInvariant());

        String[] bfs = g.bfs(start);
        System.out.print("BFS (" + start + "): ");
        cetakArray(bfs);

        String[] dfs = g.dfs(start);
        System.out.print("DFS (" + start + "): ");
        cetakArray(dfs);

        Graph.MstResult mst = g.primMst(start);
        System.out.println("\nMST Prim dari " + start + " (Total Bobot = " + mst.totalWeight + ", Edge Terpilih = " + mst.edges.length + "):");
        for (int i = 0; i < mst.edges.length; i++) {
            Graph.MstEdge e = mst.edges[i];
            System.out.println("  " + e.from + " -- " + e.to + " (bobot " + e.weight + ")");
        }
    }

    private static void cetakArray(String[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}