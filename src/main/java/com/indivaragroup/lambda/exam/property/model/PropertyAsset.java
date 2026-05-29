package com.indivaragroup.lambda.exam.property.model;

import java.text.NumberFormat;
import java.util.Locale;

public class PropertyAsset {
    private String id;
    private String namaProperty;    // contoh: "Rumah Cluster Emerald"
    private String tipeProperty;    // RUMAH, APARTEMEN, RUKO, TANAH
    private String lokasi;          // contoh: "Bekasi Timur", "Bekasi Barat", "Bekasi Selatan"
    private double harga;           // dalam Rupiah
    private int luasTanah;          // dalam m²
    private int luasBangunan;       // dalam m²
    private boolean sudahTerjual;
    private int tahunDibangun;

    public PropertyAsset(){
        this.id = "DEFAULT-ID";
    }

    public PropertyAsset(String id){
        this.id = id;
    }

    public PropertyAsset(String id, String namaProperty, String tipeProperty, String lokasi, double harga, int luasTanah, int luasBangunan, boolean sudahTerjual, int tahunDibangun) {
        this.id = id;
        this.namaProperty = namaProperty;
        this.tipeProperty = tipeProperty;
        this.lokasi = lokasi;
        this.harga = harga;
        this.luasTanah = luasTanah;
        this.luasBangunan = luasBangunan;
        this.sudahTerjual = sudahTerjual;
        this.tahunDibangun = tahunDibangun;
    }

    public String getId() {
        return id;
    }

    public String getNamaProperty() {
        return namaProperty;
    }

    public String getTipeProperty() {
        return tipeProperty;
    }

    public String getLokasi() {
        return lokasi;
    }

    public double getHarga() {
        return harga;
    }

    public int getLuasTanah() {
        return luasTanah;
    }

    public boolean isSudahTerjual() {
        return sudahTerjual;
    }

    public int getTahunDibangun() {
        return tahunDibangun;
    }

    public void cetak() {
        //[P01] Rumah Cluster Emerald | RUMAH | Bekasi Timur | Rp 1.200.000.000 | 120m² | Belum Terjual
        NumberFormat kursIndonesia = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        String kurs = kursIndonesia.format(harga);
        String terjual = "";
        if (sudahTerjual) {
            terjual = "Sudah Terjual";
        } else terjual = "Belum Terjual";
        System.out.println("[" + this.id + "] " + this.namaProperty + " | "
                + this.tipeProperty + " | " + this.lokasi + " | " + kurs + " | " + this.luasTanah + " m²" + " | " + terjual);
    }

    public static String formatRupiah(double harga){
        NumberFormat indonesiaCurrency = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        indonesiaCurrency.setMinimumFractionDigits(2);
        return indonesiaCurrency.format(harga);
    }
}