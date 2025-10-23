package org.Pluralsight;

public class StaticClasses {
    public static void main(String[] args) {

        // Test the format method with separate name components

        String formattedName1 = NameFormatter.format("Mr.", "Marc", "Fernand", "Surpris", "Jr.");

        System.out.println(formattedName1); //

        System.out.println(NameFormatter.format("Umar B Johnson"));

        System.out.println(NameFormatter.format("Dr. Martin j Luther King, PhD"));

        // Test the format method with minimum name components

        String formattedName3 = NameFormatter.format("Jenna B Garson");

        System.out.println(formattedName3);

    }

}