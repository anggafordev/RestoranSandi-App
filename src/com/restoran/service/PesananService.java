package com.restoran.service;

import com.restoran.model.MenuItem;
import com.restoran.model.ItemPesanan;
import java.util.ArrayList;
import java.util.Scanner;

public class PesananService {
    private ArrayList<ItemPesanan> pesanan;
    private MenuService menuService;
    
    public PesananService(MenuService menuService) {
        this.pesanan = new ArrayList<>();
        this.menuService = menuService;
    }
    
    public ArrayList<ItemPesanan> getPesanan() {
        return pesanan;
    }
    
    public void buatPesananBaru() {
        pesanan.clear();
    }
    
    public void tambahItemPesanan(MenuItem menu, int jumlah) {
        pesanan.add(new ItemPesanan(menu, jumlah));
    }
    
    public boolean isPesananKosong() {
        return pesanan.isEmpty();
    }
    
    public int getJumlahItemPesanan() {
        return pesanan.size();
    }
    
    public void prosesPemesanan(Scanner scanner) {
        System.out.println("\n=== PEMESANAN ===");
        menuService.tampilkanMenu();
        
        buatPesananBaru();
        int jumlahPesanan = 0;
        
        while (jumlahPesanan < 4) {
            System.out.print("\nPilih nomor menu (0 untuk selesai): ");
            int nomorMenu = scanner.nextInt();
            
            if (nomorMenu == 0) break;
            
            if (nomorMenu < 1 || nomorMenu > menuService.getDaftarMenu().size()) {
                System.out.println("Nomor menu tidak valid!");
                continue;
            }
            
            System.out.print("Jumlah: ");
            int jumlah = scanner.nextInt();
            scanner.nextLine();
            
            MenuItem menuDipilih = menuService.getMenuByIndex(nomorMenu - 1);
            tambahItemPesanan(menuDipilih, jumlah);
            jumlahPesanan++;
            
            System.out.printf("Berhasil menambahkan %s = %d\n", menuDipilih.getNama(), jumlah);
            
            if (jumlahPesanan >= 4) {
                System.out.println("Maksimal 4 menu sudah tercapai!");
                break;
            }
        }
        
        if (isPesananKosong()) {
            System.out.println("Tidak ada pesanan!");
        } else {
            System.out.println("\nPesanan berhasil dicatat!");
        }
    }
    
    public double hitungSubtotal() {
        double subtotal = 0;
        for (ItemPesanan item : pesanan) {
            subtotal += item.getTotalHarga();
        }
        return subtotal;
    }
    
    public int hitungJumlahMinuman() {
        int totalMinuman = 0;
        for (ItemPesanan item : pesanan) {
            if (item.getMenu().getKategori().equalsIgnoreCase("minuman")) {
                totalMinuman++;
            }
        }
        return totalMinuman;
    }
    
    public double cariMinumanTermurah() {
        double minumanTermurah = Double.MAX_VALUE;
        for (ItemPesanan item : pesanan) {
            if (item.getMenu().getKategori().equalsIgnoreCase("minuman")) {
                if (item.getMenu().getHarga() < minumanTermurah) {
                    minumanTermurah = item.getMenu().getHarga();
                }
            }
        }
        return minumanTermurah == Double.MAX_VALUE ? 0 : minumanTermurah;
    }
}
