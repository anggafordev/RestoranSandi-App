package com.restoran.service;

import com.restoran.model.MenuItem;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuService {
    private ArrayList<MenuItem> daftarMenu;
    
    public MenuService() {
        this.daftarMenu = new ArrayList<>();
        inisialisasiMenuDefault();
    }
    
    private void inisialisasiMenuDefault() {
        daftarMenu.add(new MenuItem("Nasi Goreng", 25000, "makanan"));
        daftarMenu.add(new MenuItem("Nasi Padang", 30000, "makanan"));
        daftarMenu.add(new MenuItem("Mie Ayam", 20000, "makanan"));
        daftarMenu.add(new MenuItem("Soto Ayam", 22000, "makanan"));
        daftarMenu.add(new MenuItem("Es Teh", 5000, "minuman"));
        daftarMenu.add(new MenuItem("Es Jeruk", 7000, "minuman"));
        daftarMenu.add(new MenuItem("Jus Alpukat", 12000, "minuman"));
        daftarMenu.add(new MenuItem("Kopi", 8000, "minuman"));
    }
    
    public ArrayList<MenuItem> getDaftarMenu() {
        return daftarMenu;
    }
    
    public MenuItem getMenuByIndex(int index) {
        if (index >= 0 && index < daftarMenu.size()) {
            return daftarMenu.get(index);
        }
        return null;
    }
    
    public void tambahMenu(String nama, double harga, String kategori) {
        daftarMenu.add(new MenuItem(nama, harga, kategori));
    }
    
    public void tampilkanMenu() {
        System.out.println("\nMAKANAN:");
        for (int i = 0; i < daftarMenu.size(); i++) {
            MenuItem item = daftarMenu.get(i);
            if (item.getKategori().equalsIgnoreCase("makanan")) {
                System.out.printf("%d. %s - Rp %.0f\n", i + 1, item.getNama(), item.getHarga());
            }
        }
        
        System.out.println("\nMINUMAN:");
        for (int i = 0; i < daftarMenu.size(); i++) {
            MenuItem item = daftarMenu.get(i);
            if (item.getKategori().equalsIgnoreCase("minuman")) {
                System.out.printf("%d. %s - Rp %.0f\n", i + 1, item.getNama(), item.getHarga());
            }
        }
    }
    
    public void inputMenuBaru(Scanner scanner) {
        System.out.print("Nama menu: ");
        String nama = scanner.nextLine();
        System.out.print("Harga: ");
        double harga = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Kategori (makanan/minuman): ");
        String kategori = scanner.nextLine();
        
        tambahMenu(nama, harga, kategori);
        System.out.println("Menu berhasil ditambahkan!");
    }
}
