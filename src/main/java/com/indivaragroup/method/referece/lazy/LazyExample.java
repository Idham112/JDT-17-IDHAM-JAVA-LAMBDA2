package com.indivaragroup.method.referece.lazy;

import java.util.function.Supplier;

public class LazyExample {
    static void log(boolean debug, Supplier<String> messageSupplier){
        if(debug){
            System.out.println("DEBUG: " + messageSupplier.get());
        }
    }

    static String heavyOperation(){
        System.out.println("Operasi berat dijalankan...");
        return "Hasil operasi berat";
    }

    public static void getLazyMethod(){
        boolean debugMode = false;

        log(debugMode, () -> heavyOperation());

        boolean debugMode2 = true;
        log(debugMode2, () -> heavyOperation());
    }
}
