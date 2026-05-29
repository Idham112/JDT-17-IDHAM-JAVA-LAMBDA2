package com.indivaragroup.method.referece.lazy;

public class NotLazyExample {
    static void log(boolean debug, String message) {
        if(debug){
            System.out.println("DEBUG" + message);
        }
    }

    static String heavyOperation(){
        System.out.println("HEAVY OPERATION STARTING.....");
        return "hasil operasi berat";
    }

    public static void getNormalNotLazyMethod(){
        boolean debugMode = false;
        log(debugMode, heavyOperation());
    }
}
