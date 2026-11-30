package com.demo;

import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.regex.Pattern;

public class Date {

	
	public static void main(String[] args) {
		
		   String s = "C_07708_DLVR_A2024042_01032024\n" +
                   "C_07708_DLVR_A2024043_01032024\n" +
                   "C_07708_DLVR_M2024043_F_01032024\n" +
                   "C_07708_DLVR_M2024043_P_01032024\n" +
                   "C_07708_DLVR_M2024044_01032024\n" +
                   "C_07708_DLVR_Z2024043_F_01032024\n" +
                   "C_07708_DLVR_Z2024043_P_01032024\n" +
                   "C_07708_DLVR_Z2024044_01032024";

        // Get the current date in the required format
        SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy");
        String currentDate = dateFormat.format(new java.util.Date());

        // Split the string into individual lines
        String[] lines = s.split("\n");

        // Pattern to check if the dynamic part is alphanumeric
        Pattern alphanumericPattern = Pattern.compile("^[A-Za-z0-9]+$");

        // Process and print the lines
        for (String line : lines) {
            if (line.contains("C_07708_DLVR")) {
                // Extract the dynamic part between the third and fourth underscores
                String[] parts = line.split("_");
                if (parts.length >= 4) {
                    String dynamicPart = parts[3];
                    
                    // Check if the dynamic part is alphanumeric
                    if (alphanumericPattern.matcher(dynamicPart).matches()) {
                        // Construct the new string with the current date
                        String updatedLine = parts[0] + "_" + parts[1] + "_" + parts[2] + "_" + currentDate;
                        System.out.println(updatedLine);
                    }
                }
            }
        }
	}
}
