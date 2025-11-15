package com.restoran.view;

import com.restoran.service.MenuService;
import com.restoran.service.PesananService;
import com.restoran.service.PembayaranService;
import java.util.Scanner;

public class RestoranUI {
    private Scanner scanner;
    private MenuService menuService;
    private PesananService pesananService;
    private PembayaranService pembayaranService;
    
    public RestoranUI() {
        this.scanner = new Scanner(System.in);
        this.menuService = new MenuService();
        this.pesananService = new PesananService(menuService);
        this.pembayaranService = new PembayaranService(pesananService);
    }
    
    public void tampilkanMenuUtama() {
        System.out.println("\n=== APLIKASI RESTORAN ===");
        System.out.println("1. Input Menu Restoran");
        System.out.println("2. Pemesanan");
        System.out.println("3. Menghitung Total Biaya");
        System.out.println("4. Mencetak Struk Pesanan");
        System.out.println("5. Keluar");
        System.out.print("Pilih menu: ");
    }
    
    public void inputMenuRestoran() {
        System.out.println("\n=== INPUT MENU RESTORAN ===");
        System.out.println("Menu yang tersedia:");
        menuService.tampilkanMenu();
        
        System.out.print("\nTambah menu baru? (y/n): ");
        String jawaban = scanner.nextLine();
        
        if (jawaban.equalsIgnoreCase("y")) {
            menuService.inputMenuBaru(scanner);
        }
    }
    
    public void jalankan() {
        boolean running = true;
        
        while (running) {
            tampilkanMenuUtama();
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (pilihan) {
                case 1:
                    inputMenuRestoran();
                    break;
                case 2:
                    pesananService.prosesPemesanan(scanner);
                    break;
                case 3:
                    pembayaranService.tampilkanRincianBiaya();
                    break;
                case 4:
                    pembayaranService.cetakStruk();
                    break;
                case 5:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        
        scanner.close();
    }
}