package resources.testdata;

import org.testng.annotations.DataProvider;

public class TestData {
    @DataProvider(name = "orderTestData")
    public Object[][] getOrderTestData() {
        return new Object[][]{
                {"Piyu", "Mahida", "piyu123@gmail.com", "4535888768", "High street",
                        "Glasgow", "G1 1DJ", "United Kingdom", "Glasgow", "Testing"},

        };

    }

        @DataProvider(name = "registrationData")
        public Object[][] getRegistrationData () {
            return new Object[][]{
                    {"Piyu", "Mahida", "07945612345", "test123", "test123"},

            };
        }

    }

