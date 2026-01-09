import java.util.*;

public class KnapsackUndianDP {

    static class Item {
        String kode;
        String merek;
        int berat;      // gram
        int nilai;      // juta rupiah

        Item(String kode, String merek, int berat, int nilai) {
            this.kode = kode;
            this.merek = merek;
            this.berat = berat;
            this.nilai = nilai;
        }
    }

    public static void main(String[] args) {
        // ===== DATA KASUS (sesuai tabel) =====
        List<Item> items = Arrays.asList(
                new Item("A", "iPhone 14", 400, 13),
                new Item("B", "Samsung Galaxy Tab S8", 600, 12),
                new Item("C", "Xiaomi 13T", 400, 6),
                new Item("D", "iPad Air 5", 500, 11),
                new Item("E", "Samsung Galaxy S23", 300, 10),
                new Item("F", "Xiaomi Pad 6", 600, 5),
                new Item("G", "Canon EOS R10 (Body)", 500, 16),
                new Item("H", "Sony A6400 (Body)", 500, 15),
                new Item("I", "Nikon Z50 (Body)", 400, 14),
                new Item("J", "Google Pixel 7", 400, 9)
        );

        int kapasitas = 300; // kapasitas tas selempang mini (gram)

        // ===== 0/1 KNAPSACK DP =====
        int n = items.size();
        int[][] dp = new int[n + 1][kapasitas + 1];

        // dp[i][w] = nilai maksimum memakai i item pertama dengan kapasitas w
        for (int i = 1; i <= n; i++) {
            Item it = items.get(i - 1);
            for (int w = 0; w <= kapasitas; w++) {
                // opsi tidak ambil
                dp[i][w] = dp[i - 1][w];

                // opsi ambil (jika muat)
                if (it.berat <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - it.berat] + it.nilai);
                }
            }
        }

        // ===== REKONSTRUKSI ITEM TERPILIH =====
        int w = kapasitas;
        List<Item> terpilih = new ArrayList<>();
        int totalBerat = 0;

        for (int i = n; i >= 1; i--) {
            // Jika dp berubah dari baris sebelumnya, berarti item i-1 diambil
            if (dp[i][w] != dp[i - 1][w]) {
                Item it = items.get(i - 1);
                terpilih.add(it);
                totalBerat += it.berat;
                w -= it.berat;
            }
        }
        Collections.reverse(terpilih);

        // ===== OUTPUT (sesuai permintaan) =====
        int nilaiMaks = dp[n][kapasitas];

        System.out.println("=== Implementasi 0/1 Knapsack DP (Kasus Undian) ===");
        System.out.println("Kapasitas Tas : " + kapasitas + " gram");
        System.out.println();

        System.out.println("Tampilkan:");
        System.out.println("- Nilai maksimum  : " + nilaiMaks + " Juta");
        System.out.println("- Total berat     : " + totalBerat + " gram");
        System.out.println("- Daftar item terpilih:");

        if (terpilih.isEmpty()) {
            System.out.println("  (Tidak ada item yang muat)");
        } else {
            for (Item it : terpilih) {
                System.out.printf("  • %s - %s | Berat: %dg | Nilai: %d Juta%n",
                        it.kode, it.merek, it.berat, it.nilai);
            }
        }
    }
}
