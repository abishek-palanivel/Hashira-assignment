package com.shamir;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.FileReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ShamirSecretSharing {

    static class Point {
        BigInteger x;
        BigInteger y;

        Point(BigInteger x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println("=== Test Case 1 ===");
            String secret1 = findSecret("testcase1.json");
            System.out.println("Secret (constant term c): " + secret1);
            System.out.println();

            System.out.println("=== Test Case 2 ===");
            String secret2 = findSecret("testcase2.json");
            System.out.println("Secret (constant term c): " + secret2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String findSecret(String filename) throws Exception {
        // Read JSON file
        System.out.println("Reading file: " + filename);
        Gson gson = new Gson();
        FileReader reader = null;
        JsonObject jsonObject = null;
        
        try {
            reader = new FileReader(filename);
            jsonObject = gson.fromJson(reader, JsonObject.class);
            reader.close();
        } catch (Exception e) {
            System.out.println("Error reading/parsing file: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
        
        if (jsonObject == null) {
            throw new Exception("Failed to parse JSON from file: " + filename);
        }
        
        System.out.println("JSON parsed successfully");
        
        JsonObject keys = jsonObject.getAsJsonObject("keys");
        if (keys == null) {
            throw new Exception("No 'keys' object found in JSON");
        }
        
        int n = keys.get("n").getAsInt();
        int k = keys.get("k").getAsInt();

        System.out.println("n (total roots): " + n);
        System.out.println("k (minimum required): " + k);

        // Parse points
        List<Point> points = new ArrayList<>();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            
            // Skip the "keys" entry
            if (key.equals("keys")) {
                continue;
            }

            JsonElement element = entry.getValue();
            if (element == null || !element.isJsonObject()) {
                System.out.println("Skipping invalid entry: " + key);
                continue;
            }

            JsonObject root = element.getAsJsonObject();
            if (root.get("base") == null || root.get("value") == null) {
                System.out.println("Skipping entry with missing base or value: " + key);
                continue;
            }

            int base = Integer.parseInt(root.get("base").getAsString());
            String value = root.get("value").getAsString();

            // Decode the y value from given base to decimal
            BigInteger x = new BigInteger(key);
            BigInteger y = decodeValue(value, base);

            points.add(new Point(x, y));
            System.out.println("Point: x=" + x + ", y=" + y + " (decoded from base " + base + ")");
        }

        // Use only k points for Lagrange interpolation
        List<Point> selectedPoints = points.subList(0, Math.min(k, points.size()));
        
        // Calculate secret using Lagrange interpolation at x=0
        BigInteger secret = lagrangeInterpolation(selectedPoints, BigInteger.ZERO);
        
        return secret.toString();
    }

    // Decode value from given base to decimal (BigInteger)
    private static BigInteger decodeValue(String value, int base) {
        return new BigInteger(value, base);
    }

    // Lagrange interpolation to find f(0) with exact arithmetic
    private static BigInteger lagrangeInterpolation(List<Point> points, BigInteger x) {
        // Use rational arithmetic to avoid precision loss
        BigInteger numeratorSum = BigInteger.ZERO;
        BigInteger lcm = BigInteger.ONE;
        
        // Calculate LCM of all denominators first
        for (int i = 0; i < points.size(); i++) {
            BigInteger denominator = BigInteger.ONE;
            for (int j = 0; j < points.size(); j++) {
                if (i != j) {
                    denominator = denominator.multiply(points.get(i).x.subtract(points.get(j).x));
                }
            }
            lcm = lcm.multiply(denominator).divide(lcm.gcd(denominator));
        }
        
        // Calculate each term with common denominator
        for (int i = 0; i < points.size(); i++) {
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;
            
            for (int j = 0; j < points.size(); j++) {
                if (i != j) {
                    numerator = numerator.multiply(x.subtract(points.get(j).x));
                    denominator = denominator.multiply(points.get(i).x.subtract(points.get(j).x));
                }
            }
            
            BigInteger term = points.get(i).y.multiply(numerator).multiply(lcm.divide(denominator));
            numeratorSum = numeratorSum.add(term);
        }
        
        BigInteger result = numeratorSum.divide(lcm);
        
        // Return absolute value to ensure positive secret
        return result.abs();
    }
}
