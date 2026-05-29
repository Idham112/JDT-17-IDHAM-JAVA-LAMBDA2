package com.indivaragroup.lambda.exam.interfacing.tokoPakaian;

import java.util.ArrayList;
import java.util.List;
import java.util.function.*;

public class TokoPakaian {
    public static void main(String[] args) {

        ArrayList<PakaianDTO> listPakaian = new ArrayList<>();
        listPakaian.add(new PakaianDTO("Nike Boxer", "Boxer", false, 150000, "male"));
        listPakaian.add(new PakaianDTO("Calvin Klein Trunks", "Trunks", true, 250000, "male"));
        listPakaian.add(new PakaianDTO("Adidas Shorts", "Shorts", false, 120000, "male"));
        listPakaian.add(new PakaianDTO("Victoria's Secret G-String", "G-string", false, 95000, "female"));
        listPakaian.add(new PakaianDTO("Hanes Boxer", "Boxer", false, 80000, "male"));
        listPakaian.add(new PakaianDTO("Calvin Klein Bikini", "Bikini", false, 180000, "female"));
        listPakaian.add(new PakaianDTO("La Senza Thong", "Thong", false, 110000, "female"));
        listPakaian.add(new PakaianDTO("Sloggi Hipster", "Hipster", false, 135000, "female"));
        listPakaian.add(new PakaianDTO("La Senza Lace G-String", "G-string", false, 125000, "female"));
        listPakaian.add(new PakaianDTO("Aerie Seamless G-String", "G-string", false, 85000, "female"));
        listPakaian.add(new PakaianDTO("Boody Bamboo G-String", "G-string", false, 140000, "female"));
        listPakaian.add(new PakaianDTO("Fleur Du Mal Silk G-String", "G-string", false, 350000, "female"));

        //Mas Bagus
        //STEP 1
        Consumer<ArrayList<PakaianDTO>> showPakaian = list -> {
            System.out.println("Step 1 Pakaian List:");
            for (PakaianDTO item : list) {
                if (item.gender.equalsIgnoreCase("male")) {
                    System.out.println(item.name);
                }
            }
        };
        showPakaian.accept(listPakaian);

        //STEP 2
        System.out.println("");
        Predicate<PakaianDTO> duaPilihanBagus = (pakaian) ->
                pakaian.model.equalsIgnoreCase("Boxer") ||
                        pakaian.model.equalsIgnoreCase("Trunks");

        System.out.println("Step 2: Dua pilihan Mas Bagus");
        for (PakaianDTO item : listPakaian) {
            if (duaPilihanBagus.test(item)) {
                System.out.println(item.name);
            }
        }

        //STEP 3
        System.out.println("");
        PakaianDTO pilihanBagus1 = listPakaian.get(0);

        BiPredicate<PakaianDTO, String> pilihanBagusAvailable = (etalase, pilihan) ->
                etalase.name.equalsIgnoreCase(pilihan);

        for (PakaianDTO item : listPakaian) {
            if (item.name.equalsIgnoreCase(pilihanBagus1.name)) {
                System.out.println("Step 3: " + item.name + " tersedia untuk Mas Bagus");
            }
        }

        //STEP 4
        System.out.println("");
        Function<String, Integer> hargaPilihanBagus = (value) -> {
            for (PakaianDTO item : listPakaian) {
                if (item.name.equalsIgnoreCase(value)) {
                    //System.out.println("Step 4: Harga untuk " + item.name + " adalah " + item.price);
                    return item.price;
                }
            }
            return 0;
        };
        System.out.println("Step 4: Harga pilihan Mas Bagus " + hargaPilihanBagus.apply(pilihanBagus1.name));

        //STEP 5
        System.out.println("");
        PakaianDTO pilihanBagus2 = listPakaian.get(1);

        BiFunction<PakaianDTO, PakaianDTO, String> bandingHarga = (pakaian1, pakaian2) -> {
            String more = "";
            String less = "";
            if (pakaian1.price > pakaian2.price) {
                more = pakaian1.name;
                less = pakaian2.name;
            } else {
                more = pakaian2.name;
                less = pakaian1.name;
            }
            return more + " lebih mahal dari " + less;
        };
        System.out.println("Step 5: " + bandingHarga.apply(pilihanBagus1, pilihanBagus2));

        //Step 6
        System.out.println("");
        Predicate<PakaianDTO> trendingCheck = (value) -> value.isLimitedEdition;

        if (trendingCheck.test(pilihanBagus1)) {
            System.out.println(pilihanBagus1.name + " is not a limited item, the price will not increase!");
        } else {
            System.out.println(pilihanBagus1.name + " is a limited item, the price will increase!");
        }

        //Step 7
        System.out.println("");
        Supplier<String> finalChoice = () -> "Step 7: Mas Bagus telah membeli " + pilihanBagus1.name;
        Consumer<PakaianDTO> struk = (pakaianAkhir) -> {
            System.out.println("\nTerima Kasih telah berbelanja di Toko kami");
            System.out.println("Barang pilihan anda adalah: " + pakaianAkhir.name);
            System.out.println("Harga barang anda: " + pakaianAkhir.price);
        };

        System.out.println(finalChoice.get());
        struk.accept(pilihanBagus1);

        //RENA MIYASHITA
        //Step 1
        System.out.println("");
        System.out.println("Rena Miyashita");
        Predicate<PakaianDTO> isGString = (item) -> item.model.equalsIgnoreCase("G-string");
        Function<ArrayList<PakaianDTO>, ArrayList<String>> getModelNames = (list) -> {
            ArrayList<String> pakaianWanita = new ArrayList<>();
            for (PakaianDTO item : list) {
                if (isGString.test(item)) {
                    pakaianWanita.add(item.name);
                }
            }
            return pakaianWanita;
        };

        ArrayList<String> hasilFilterWanita = getModelNames.apply(listPakaian);
        System.out.println("Step 1: " + hasilFilterWanita);

        //Step 2
        System.out.println("");
        BiConsumer<ArrayList<PakaianDTO>, String> rekomendasiToko = (list, name) ->{
          boolean found = false;
          for (PakaianDTO item : list) {
              if(item.name.equalsIgnoreCase(name)) {
                  System.out.println("Step 2: Beli yang tipis, " + item.name + ", model " + item.model + " saja");
                  found = true;
                  break;
              }
          }
          if(!found) {
              System.out.println("Barang sedang habis!");
          }
        };

        rekomendasiToko.accept(listPakaian, "Victoria's Secret G-String");

        //Step 3
        System.out.println("");
        Supplier<PakaianDTO> rekomendasifinal = () -> {
            return listPakaian.get(3);
        };
        System.out.println("Step 3: Toko merekomendasikan: " + rekomendasifinal.get().name);

        Consumer<PakaianDTO> renaMenerima = (product) -> {
            System.out.println("Rena menerima rekomendasi toko: " + product.name);
            System.out.println("Model: " + product.model + " dengan harga " + product.price);
        };

        renaMenerima.accept(rekomendasifinal.get());

        //Step 4
        System.out.println("");
        Function<PakaianDTO, Integer> getHarga = (pakaian) -> (Integer) pakaian.price;

        Consumer<PakaianDTO> tampilanHarga = (pakaian) -> {
            System.out.println("Step 4: Harga untuk pakaian " + pakaian.name + " adalah " +  getHarga.apply(pakaian));
        };
        tampilanHarga.accept(listPakaian.get(3));
    }
}
