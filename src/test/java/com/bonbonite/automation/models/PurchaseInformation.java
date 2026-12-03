
package com.bonbonite.automation.models;

public class PurchaseInformation {

    private Authentication authentication;
    private Product product;

    public Authentication getAuthentication() {
        return authentication;
    }

    public Product getProduct() {
        return product;
    }

    public static class Authentication {

        private String identificationAlias;
        private String passwordAlias;

        public String getIdentificationAlias() {
            return identificationAlias;
        }

        public String getPasswordAlias() {
            return passwordAlias;
        }
    }

    public static class Product {

        private String name;
        private int quantity;

        public String getName() {
            return name;
        }

        public int getQuantity() {
            return quantity;
        }
    }
}
