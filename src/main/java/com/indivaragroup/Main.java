package com.indivaragroup;

import com.indivaragroup.lambda.exam.interfacing.ExampleInterface;
import com.indivaragroup.lambda.exam.interfacing.ExampleParameterInterface;
import com.indivaragroup.method.referece.lazy.LazyExample;
import com.indivaragroup.method.referece.lazy.NotLazyExample;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        /*
        //cara lama
        ExampleInterface example1 = new ExampleInterface() {
            @Override
            public void run() {
                System.out.println("Hello World");
            }
        };

        //cara baru
        ExampleInterface example2 = () -> System.out.println("Hello World new");

        example1.run();
        example2.run();

        ExampleParameterInterface exampleParameterInterfaceUpperCase = (exampleValue) -> exampleValue.toUpperCase();
        ExampleParameterInterface exampleParameterInterfaceLowerCase = (exampleValue) -> exampleValue.toLowerCase();

        System.out.println(exampleParameterInterfaceUpperCase.runTransform("hello"));
        System.out.println(exampleParameterInterfaceLowerCase.runTransform("HELLO"));


        //Consumer and BiConsumer
        Consumer<String> display = a -> System.out.println(a);
        display.accept("Joko");

        //Function
        Function<String, Integer> getLength = (text) -> {
            //Bayak logic disini
            return text.length();
        };
        System.out.println(getLength.apply("Joko"));

        //Function andThen, connecting multiple Function
        Function<String, String> toUpper = name -> name.toUpperCase();
        Function<String, String> addGreeting = name -> "Hello " + name;
        Function<String, String> greetUpper = toUpper.andThen(addGreeting);
        System.out.println(greetUpper.apply("Joko"));


        Predicate<Integer> isEven = (num) -> num % 2 == 0;
        System.out.println(isEven.test(4));
        System.out.println(isEven.test(7));

        Predicate<Integer> isPositive = (num) -> num > 0;
        Predicate<Integer> isPositiveEven = isEven.and(isPositive);
        System.out.println(isPositive.test(4));
        System.out.println(isPositive.test(-7));


        Supplier<String> greeting = () -> "Welcome to java lambda class";
        System.out.println(greeting.get());

        //lambda
        Function<String, String> upper1 = (value) -> value.toUpperCase();

        //method reference
        Function<String, String> upper2 = String::toUpperCase;

        System.out.println(upper1.apply("Hello"));
        System.out.println(upper2.apply("Hello"));

        //Contoh lain
        Function<String, Integer> getLen1 = (value) -> value.length();
        Function<String, Integer> getLen2 = String::length;

        System.out.println(getLen1.apply("Java"));
        System.out.println(getLen2.apply("Java"));


        List<String> names = List.of("Budi", "Citra", "Dani", "Eka");

        names.stream()
                .map(String::toLowerCase)
                .forEach(System.out::println);

        Map<String, String> objectMapArtistAV = new HashMap<>();
        objectMapArtistAV.put("WANITA", "Remu");
        objectMapArtistAV.put("WANITA", "Remi");
        objectMapArtistAV.put("WANITA", "Hinako");
        objectMapArtistAV.put("WANITA", "Karen");
        objectMapArtistAV.put("WANITA", "Hikaru");

        for(Map.Entry<String, String> entry : objectMapArtistAV.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        objectMapArtistAV.forEach((key, value) -> {
            System.out.println(key + " : " + value);
        });
*/
        NotLazyExample.getNormalNotLazyMethod();
        LazyExample.getLazyMethod();






        /*
        Ini versi rapih dari skenario kamu, sudah saya mapping ke functional interface yang sesuai:
java
/*
 * ═══════════════════════════════════════════════════════════════════
 *          TOKO PAKAIAN DALAM & PAKAIAN BERENANG
 * ═══════════════════════════════════════════════════════════════════
 *
 * FUNCTIONAL INTERFACE YANG DIGUNAKAN:
 *   - Consumer, BiConsumer
 *   - Function, BiFunction
 *   - Predicate, BiPredicate
 *   - Supplier
 *
 * ACTRESS (PEMBELI):
 *   - BAGUS          → Pria
 *   - RENA MIYASHITA → Wanita
 *
 * ═══════════════════════════════════════════════════════════════════
 *
 * SKENARIO 1: BAGUS (Pria) — Beli Pakaian Dalam
 * ───────────────────────────────────────────────────────────────────
 *
 * STEP 1 - [Consumer]
 *   Bagus datang ke toko, melihat-lihat produk di etalase.
 *   → Consumer<List<Product>> : tampilkan semua produk di etalase.
 *
 * STEP 2 - [Predicate]
 *   Bagus bingung memilih antara 2 model:
 *     a. Model Segitiga (celana dalam biasa)
 *     b. Model Belalai (boxer/trunk)
 *   → Predicate<Product> : filter produk berdasarkan model/category.
 *
 * STEP 3 - [BiPredicate]
 *   Bagus menentukan pilihan: Model Segitiga.
 *   → BiPredicate<Product, String> : validasi produk sesuai model & size.
 *
 * STEP 4 - [Function]
 *   Bagus ingin tahu harga Model Segitiga.
 *   → Function<Product, String> : ambil info harga dari produk yang dipilih.
 *
 * STEP 5 - [BiFunction]
 *   Bagus compare harga Model Segitiga vs Model Belalai.
 *   → BiFunction<Product, Product, String> : bandingkan harga 2 produk,
 *     return hasil perbandingan.
 *
 * STEP 6 - [Predicate]
 *   Bagus memprediksi harga Model Segitiga akan naik di kemudian hari.
 *   → Predicate<Product> : cek apakah produk termasuk kategori yang
 *     harganya cenderung naik (misal: limited edition / trending).
 *
 * STEP 7 - [Supplier]
 *   Bagus akhirnya memutuskan untuk beli Model Belalai.
 *   → Supplier<Product> : supply/generate keputusan akhir produk yang dibeli.
 *   → Consumer<Product> : proses pembelian & cetak struk.
 *
 * ═══════════════════════════════════════════════════════════════════
 *
 * SKENARIO 2: RENA MIYASHITA (Wanita) — Beli Pakaian Berenang
 * ───────────────────────────────────────────────────────────────────
 *
 * STEP 1 - [Function + Predicate]
 *   Rena melihat etalase, langsung filter produk:
 *   harus kategori "tipis" (bahan ringan).
 *   → Predicate<Product> : filter berdasarkan kategori bahan.
 *   → Function<List<Product>, List<Product>> : transform list → hasil filter.
 *
 * STEP 2 - [BiConsumer]
 *   Rena masih bingung setelah filter. Pemilik toko memberi saran:
 *   "Beli yang tipis, merek X, model Y."
 *   → BiConsumer<Product, String> : tampilkan saran (produk + alasan/rekomendasi).
 *
 * STEP 3 - [Supplier + Consumer]
 *   Rena setuju dengan saran pemilik toko, memilih produk yang disarankan.
 *   → Supplier<Product> : supply produk rekomendasi dari pemilik toko.
 *   → Consumer<Product> : Rena menerima/mengambil produk tersebut.
 *
 * STEP 4 - [Function]
 *   Rena bertanya: "Harganya berapa?"
 *   → Function<Product, Double> : ambil harga produk.
 *   → Consumer<String> : tampilkan harga ke customer.
 *
 * ═══════════════════════════════════════════════════════════════════

### Ringkasan Mapping:
| Step | Bagus (Pria) | Rena (Wanita) |
                |------|-------------|---------------|
                | Lihat etalase | Consumer | Function + Predicate |
                | Bingung pilih | Predicate | BiConsumer (saran toko) |
                | Tentukan pilihan | BiPredicate | Supplier + Consumer |
                | Tanya harga | Function | Function |
                | Compare produk | BiFunction | — |
| Prediksi/analisa | Predicate | — |
| Keputusan akhir | Supplier | — |
 */

    }
}

