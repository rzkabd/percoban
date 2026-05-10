import java.util.Scanner;

public class tugasku {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String[] menu = {
                "Bakso",
                "Mie Ayam",
                "Mie Ayam Bakso",
                "Es Teh",
                "Jus Jeruk"
            };
            
            int[] harga = {
                14000,
                13000,
                20000,
                5000,
                7000
            };
            
            String[] kategori = {
                "Makanan",
                "Makanan",
                "Makanan",
                "Minuman",
                "Minuman"
            };
            
            System.out.println("===== MENU RESTORAN =====");
            for (int i = 0; i < menu.length; i++) {
                System.out.println((i + 1) + ". " + menu[i]
                        + " | " + kategori[i]
                        + " | Rp" + harga[i]);
            }
            
            int[] pilihMenu = new int[4];
            int[] jumlahPesan = new int[4];
            
            int jumlahItem;
            
            do {
                System.out.print("\nBerapa total jenis menu yang ingin dipesan? (maks 4): ");
                jumlahItem = input.nextInt();
                if (jumlahItem > 4 || jumlahItem <= 0) {
                System.out.println("Input tidak valid! Maksimal 4 menu.");
                }
            } while (jumlahItem > 4 || jumlahItem <= 0);

            
            for (int i = 0; i < jumlahItem; i++) {
                System.out.print("\nPilih nomor menu: ");
                pilihMenu[i] = input.nextInt() - 1;
                
                System.out.print("Jumlah pesanan: ");
                jumlahPesan[i] = input.nextInt();
            }
            
            double subtotal = 0;
            double diskon = 0;
            double pajak;
            double biayaPelayanan = 20000;
            double promoMinuman = 0;
            
            System.out.println("\n========== STRUK PEMBAYARAN ==========");
            System.out.println("Menu\tJumlah\tHarga\tTotal");
            
            for (int i = 0; i < jumlahItem; i++) {
                
                int index = pilihMenu[i];
                int totalPerItem = harga[index] * jumlahPesan[i];
                
                // Promo beli 1 gratis 1 minuman
                if (subtotal > 50000 && kategori[index].equals("Minuman")) {
                    
                    int gratis = jumlahPesan[i] / 2;
                    promoMinuman += gratis * harga[index];
                }
                
                subtotal += totalPerItem;
                
                System.out.println(menu[index] + "\t"
                        + jumlahPesan[i] + "\tRp"
                        + harga[index] + "\tRp"
                        + totalPerItem);
            }
            
            if (subtotal > 100000) {
                diskon = subtotal * 0.10;
            }
            
            pajak = subtotal * 0.10;
            
            double totalBayar = subtotal + pajak + biayaPelayanan
                    - diskon - promoMinuman;
            
            System.out.println("======================================");
            System.out.println("Subtotal          : Rp" + subtotal);
            System.out.println("Pajak 10%         : Rp" + pajak);
            System.out.println("Biaya Pelayanan   : Rp" + biayaPelayanan);
            
            if (diskon > 0) {
                System.out.println("Diskon 10%        : -Rp" + diskon);
            }
            
            if (promoMinuman > 0) {
                System.out.println("Promo Minuman     : -Rp" + promoMinuman);
            }
            
            System.out.println("--------------------------------------");
            System.out.println("TOTAL BAYAR       : Rp" + totalBayar);
            System.out.println("======================================");
        }
    }
}
