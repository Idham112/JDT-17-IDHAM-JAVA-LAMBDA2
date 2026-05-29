package com.indivaragroup.lambda.exam.property.service;

import com.indivaragroup.lambda.exam.property.data.PropertyDataProvider;
import com.indivaragroup.lambda.exam.property.model.PropertyAsset;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class PropertyService {

    public void propertyNotSold() {
        List<PropertyAsset> properties = PropertyDataProvider.getAllProperties();
        List<PropertyAsset> copyProperties = new ArrayList<>(properties);

        copyProperties.removeIf(PropertyAsset::isSudahTerjual);
        copyProperties.forEach(PropertyAsset::cetak);
    }

    public void sortHarga(String sortDirection) {
        List<PropertyAsset> properties = PropertyDataProvider.getAllProperties();
        List<PropertyAsset> copyProperties = new ArrayList<>(properties);

        if (sortDirection.equals("asc")) {
            copyProperties.sort(Comparator.comparingDouble(PropertyAsset::getHarga));
        } else if (sortDirection.equals("desc")) {
            copyProperties.sort(Comparator.comparingDouble(PropertyAsset::getHarga).reversed());
        }

        copyProperties.forEach(PropertyAsset::cetak);
    }

    public void filterStreamProperty() {
        List<PropertyAsset> properties = PropertyDataProvider.getAllProperties();

        List<PropertyAsset> rumah = properties.stream()
                .filter(property -> "RUMAH".equalsIgnoreCase(property.getTipeProperty()))
                .collect(Collectors.toList());
        System.out.println("Tipe RUMAH");
        rumah.forEach(PropertyAsset::cetak);

        List<PropertyAsset> bekasi = properties.stream()
                .filter(property -> "Bekasi Selatan".equalsIgnoreCase(property.getLokasi()))
                .collect(Collectors.toList());
        System.out.println("\nBekasi Selatan");
        bekasi.forEach(PropertyAsset::cetak);

        List<PropertyAsset> harga = properties.stream()
                .filter(property -> property.getHarga() < 1000000000.0)
                .collect(Collectors.toList());
        System.out.println("\nHarga Rumah Dibawa 1M");
        harga.forEach(PropertyAsset::cetak);

        Predicate<PropertyAsset> luasLebihBesar = property -> property.getLuasTanah() > 100;
        Predicate<PropertyAsset> belumTerjual = property -> !property.isSudahTerjual();

        List<PropertyAsset> luasBelumTerjual = properties.stream()
                .filter(luasLebihBesar.and(belumTerjual))
                .collect(Collectors.toList());
        System.out.println("Luas > 100m² dan  Belum Terjual");
        luasBelumTerjual.forEach(PropertyAsset::cetak);


    }

    public void transformAttributeProperty() {
        //mengambil nama property
        List<String> properties = PropertyDataProvider.getAllProperties().stream()
                .map(PropertyAsset::getNamaProperty)
                .collect(Collectors.toList());

        System.out.println("Nama Property");
        properties.forEach(System.out::println);

        List<String> propertyUpperCase = PropertyDataProvider.getAllProperties().stream()
                .map(PropertyAsset::getNamaProperty)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("\nNama Property Upper Case");
        propertyUpperCase.forEach(System.out::println);

        List<String> hargaRupiah = PropertyDataProvider.getAllProperties().stream()
                .map(PropertyAsset::getHarga)
                .map(PropertyAsset::formatRupiah)
                .collect(Collectors.toList());
        System.out.println("\nHarga Rupiah");
        hargaRupiah.forEach(System.out::println);
    }

    public void totalHargaNotSold() {
        double total = PropertyDataProvider.getAllProperties().stream()
                .filter(p -> !p.isSudahTerjual())
                .mapToDouble(PropertyAsset::getHarga)
                .sum();
        System.out.println("Total Harga Property belum terjual: " + PropertyAsset.formatRupiah(total));
    }

    public void groupProperty() {
        //group by tipe rumah
        //key adalah tipe property, dan value adalah daftar dari property itu sendiri
        Map<String, List<PropertyAsset>> propertiesPerType = PropertyDataProvider.getAllProperties().stream()
                .collect(Collectors.groupingBy(PropertyAsset::getTipeProperty));

        propertiesPerType.forEach((tipe, properti) -> {
            System.out.println("Tipe: " + tipe);
            properti.forEach(PropertyAsset::cetak);
        });

        //group by lokasi bersama jumlahnya
        //String adalah key, which is nama lokasi
        //long adalah value which is hasil perhitungan
        Map<String, Long> countPerLocation = PropertyDataProvider.getAllProperties().stream()
                .collect(Collectors.groupingBy(
                        PropertyAsset::getLokasi,
                        Collectors.counting()
                ));
        System.out.println("\nJumlah Property per Lokasi");
        countPerLocation.forEach((lokasi, count) -> {
            System.out.println("Lokasi: " + lokasi + " - " + count);
        });

        //group by terjual/belum terjual
        //boolean adalah key which is terjual atau belum terjual
        Map<Boolean, List<PropertyAsset>> groupStatus = PropertyDataProvider.getAllProperties().stream()
                .collect(Collectors.partitioningBy(PropertyAsset::isSudahTerjual));
        System.out.println("\nTerjual");
        groupStatus.getOrDefault(true, List.of()).forEach(PropertyAsset::cetak);

        System.out.println("\nBelum Terjual");
        groupStatus.getOrDefault(false, List.of()).forEach(PropertyAsset::cetak);
    }

    public void supplierProperty() {
        Supplier<PropertyAsset> propertySupplier = PropertyAsset::new;

        PropertyAsset newProperty = propertySupplier.get();

        System.out.println("New Property: " + newProperty);
    }

    public void sortChainedComparator() {
        List<PropertyAsset> properties = PropertyDataProvider.getAllProperties();

        properties.sort(Comparator.comparing(PropertyAsset::getLokasi)
                .thenComparing(Comparator.comparingDouble(PropertyAsset::getHarga).reversed()));
        System.out.println("\nLokasi (asc) lalu Harga(desc)");
        properties.forEach(PropertyAsset::cetak);

        properties.sort(Comparator.comparing(PropertyAsset::getTipeProperty)
                .thenComparing(Comparator.comparingInt(PropertyAsset::getTahunDibangun).reversed()));
        System.out.println("\ntipe (asc) lalu tahun(desc)");
        properties.forEach(PropertyAsset::cetak);
    }

    public void generateReport() {
        List<PropertyAsset> properties = PropertyDataProvider.getAllProperties();

        long totalProperties = properties.size();
        long totalTerjual = properties.stream().filter(PropertyAsset::isSudahTerjual).count();
        long totalBelumTejual = totalProperties - totalTerjual;

        //belum terjual dan sort by harga
        List<PropertyAsset> sortBelumTerjual = properties.stream()
                .filter(p -> !p.isSudahTerjual())
                .sorted(Comparator.comparingDouble(PropertyAsset::getHarga))
                .collect(Collectors.toList());

        double totalHargaBelumTerjual = sortBelumTerjual.stream()
                .mapToDouble(PropertyAsset::getHarga)
                .sum();

        Map<String, Long> lokasi = properties.stream()
                .collect(Collectors.groupingBy(PropertyAsset::getLokasi, Collectors.counting()));

        System.out.println("LAPORAN ASSETS PROPERTY BEKASI REALTY GROUP");
        System.out.println("\nTotal Property: " + totalProperties);
        System.out.println("Total Terjual: " + totalTerjual);
        System.out.println("Tersedia: " + totalBelumTejual);

        System.out.println("\nPROPERTY TERSEDIA (Sorted by Harga)");
        sortBelumTerjual.forEach(p -> System.out.printf("%s | %-25s | %s%n",
                p.getId(), p.getNamaProperty(), PropertyAsset.formatRupiah(p.getHarga())));

        System.out.println("\nTOTAL NILAI ASSETS TERSEDIA");
        System.out.println("Total: " + PropertyAsset.formatRupiah(totalHargaBelumTerjual));

        System.out.println("\nDISTRIBUSI PER LOKASI");
        lokasi.forEach((location, jumlah) ->
                System.out.println(location + " : " + jumlah + " property"));
    }
}
