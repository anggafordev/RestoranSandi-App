package com.restoran.model;

public class ItemPesanan {
     private MenuItem menu;
    private int jumlah;
    
    public ItemPesanan(MenuItem menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }
    
    public MenuItem getMenu() {
        return menu;
    }
    
    public int getJumlah() {
        return jumlah;
    }
    
    public double getTotalHarga() {
        return menu.getHarga() * jumlah;
    }
}
