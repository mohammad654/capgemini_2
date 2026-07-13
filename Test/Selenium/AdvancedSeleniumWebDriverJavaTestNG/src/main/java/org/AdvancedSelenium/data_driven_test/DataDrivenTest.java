package org.AdvancedSelenium.data_driven_test;


import org.testng.annotations.DataProvider;

public class DataDrivenTest {


    @DataProvider(name = "filesDDT")
    protected static Object[][] files() {
        return new Object[][]{
                {1, "index.html"},
                {2, "logo.png"},
                {3, "text.txt"}};
    }
}
