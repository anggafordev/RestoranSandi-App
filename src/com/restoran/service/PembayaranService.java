package com.restoran.service;

import com.restoran.model.ItemPesanan;

public class PembayaranService {
    private static final double PAJAK_RATE = 0.10;
    private static final double BIAYA_PELAYANAN = 20000;
    private static final double DISKON_RATE = 0.10;
    private static final double THRESHOLD_DISKON = 100000;
    private static final double THRESHOLD_PENAWARAN = 50000;
    
    private PesananService pesananService;
    
    public PembayaranService(PesananService pesananService) {
        this.pesananService = pesananService;
    }
    
    public double hitungPajak(double subtotal) {
        return subtotal * PAJAK_RATE;
    }
    
    public double getBiayaPelayanan() {
        return BIAYA_PELAYANAN;
    }
    
    public double hitungDiskon(double totalSebelumDiskon) {
        if (totalSebelumDiskon > THRESHOLD_DISKON) {
            return totalSebelumDiskon * DISKON_RATE;
        }
        return 0;
    }
    
    public double hitungPenawaran(double totalSebelumDiskon) {
        int totalMinuman = pesananService.hitungJumlahMinuman();
        if (totalSebelumDiskon > THRESHOLD_PENAWARAN && totalMinuman > 0) {
            return pesananService.cariMinumanTermurah();
        }
        return 0;
    }
    
    public void tampilkanRincianBiaya() {
        if (pesananService.isPesananKosong()) {
            System.out.println("\nBelum ada pesanan!");
            return;
        }
        
        System.out.println("\n=== MENGHITUNG TOTAL BIAYA ===");
        
        double subtotal = pesananService.hitungSubtotal();
        
        System.out.println("\nRincian Pesanan:");
        for (ItemPesanan item : pesananService.getPesanan()) {
            double totalItem = item.getTotalHarga();
            System.out.printf("%s x%d = Rp %.0f\n", 
                item.getMenu().getNama(), item.getJumlah(), totalItem);
        }
        
        System.out.printf("\nSubtotal: Rp %.0f\n", subtotal);
        
        double pajak = hitungPajak(subtotal);
        System.out.printf("Pajak (10%%): Rp %.0f\n", pajak);
        
        double biayaPelayanan = getBiayaPelayanan();
        System.out.printf("Biaya Pelayanan: Rp %.0f\n", biayaPelayanan);
        
        double totalSebelumDiskon = subtotal + pajak + biayaPelayanan;
        System.out.printf("Total Sebelum Diskon: Rp %.0f\n", totalSebelumDiskon);
        
        double diskon = hitungDiskon(totalSebelumDiskon);
        if (diskon > 0) {
            System.out.printf("\nDiskon 10%% (Total > Rp 100.000): -Rp %.0f\n", diskon);
        }
        
        double penawaran = hitungPenawaran(totalSebelumDiskon);
        if (penawaran > 0) {
            System.out.printf("Penawaran Beli 1 Gratis 1 Minuman (Total > Rp 50.000): -Rp %.0f\n", penawaran);
        }
        
        double totalAkhir = totalSebelumDiskon - diskon - penawaran;
        System.out.println("\n" + "=".repeat(40));
        System.out.printf("TOTAL BIAYA: Rp %.0f\n", totalAkhir);
        System.out.println("=".repeat(40));
    }
    
    public void cetakStruk() {
        if (pesananService.isPesananKosong()) {
            System.out.println("\nBelum ada pesanan!");
            return;
        }
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("              STRUK PEMESANAN");
        System.out.println("            RESTORAN SEDERHANA");
        System.out.println("=".repeat(50));
        
        double subtotal = pesananService.hitungSubtotal();
        
        System.out.println("\nItem Pesanan:");
        System.out.println("-".repeat(50));
        for (ItemPesanan item : pesananService.getPesanan()) {
            double totalItem = item.getTotalHarga();
            System.out.printf("%-20s x%-3d @ Rp %8.0f = Rp %9.0f\n", 
                item.getMenu().getNama(), item.getJumlah(), 
                item.getMenu().getHarga(), totalItem);
        }
        
        System.out.println("-".repeat(50));
        System.out.printf("%-38s Rp %9.0f\n", "Subtotal:", subtotal);
        
        double pajak = hitungPajak(subtotal);
        System.out.printf("%-38s Rp %9.0f\n", "Pajak (10%):", pajak);
        
        double biayaPelayanan = getBiayaPelayanan();
        System.out.printf("%-38s Rp %9.0f\n", "Biaya Pelayanan:", biayaPelayanan);
        
        double totalSebelumDiskon = subtotal + pajak + biayaPelayanan;
        
        double diskon = hitungDiskon(totalSebelumDiskon);
        if (diskon > 0) {
            System.out.printf("%-38s -Rp %8.0f\n", "Diskon 10%:", diskon);
        }
        
        double penawaran = hitungPenawaran(totalSebelumDiskon);
        if (penawaran > 0) {
            System.out.printf("%-38s -Rp %8.0f\n", "Penawaran Gratis 1 Minuman:", penawaran);
        }
        
        double totalAkhir = totalSebelumDiskon - diskon - penawaran;
        
        System.out.println("=".repeat(50));
        System.out.printf("%-38s Rp %9.0f\n", "TOTAL PEMBAYARAN:", totalAkhir);
        System.out.println("=".repeat(50));
        System.out.println("\n         Terima kasih atas kunjungan Anda!");
        System.out.println("              Selamat menikmati!");
        System.out.println("=".repeat(50));
    }
}