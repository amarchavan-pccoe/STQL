package com.example.DSLkarate;

import com.intuit.karate.junit5.Karate;

class ProductTest {

    @Karate.Test
    Karate testProduct() {
        return Karate.run("student_crud").relativeTo(getClass());
    }
}