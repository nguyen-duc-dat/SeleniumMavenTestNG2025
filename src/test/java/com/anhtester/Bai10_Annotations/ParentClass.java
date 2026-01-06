package com.anhtester.Bai10_Annotations;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class ParentClass{

    @BeforeSuite
    public void beforeSuiteParent() {
        System.out.println("Before Suite PARENT");
    }

    @AfterSuite
    public void afterSuiteParent() {
        System.out.println("After Suite PARENT");
    }

    @BeforeTest
    public void beforeTestParent() {
        System.out.println("Before Test PARENT");
    }

    @AfterTest
    public void afterTestParent() {
        System.out.println("After Test PARENT");
    }
}
