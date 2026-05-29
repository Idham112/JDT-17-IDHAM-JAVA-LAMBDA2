package com.indivaragroup.method.referece.optional;

import java.util.Optional;

public class NullExample {
    static Optional<String> findUser(int id){
        if(id == 1){
            return Optional.of("budi");
        }
        return Optional.empty();
    }
}
