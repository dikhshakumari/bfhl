package com.dikhsha.bfhl.service.impl;

import com.dikhsha.bfhl.dto.ApiRequest;
import com.dikhsha.bfhl.dto.ApiResponse;
import com.dikhsha.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "dikhsha_kumari_25102004";
    private static final String EMAIL = "dikhsha1649.be23@chitkara.edu.in";
    private static final String ROLL_NUMBER = "2310991649";

    @Override
    public ApiResponse processArray(ApiRequest request) {
        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;
        StringBuilder allAlphabets = new StringBuilder();

        // Process each element in the data array
        for (String element : request.getData()) {
            if (isNumeric(element)) {
                // Handle numeric strings (multi-digit numbers)
                long number = Long.parseLong(element);
                if (number % 2 == 0) {
                    evenNumbers.add(element);
                } else {
                    oddNumbers.add(element);
                }
                sum += number;
            } else if (isAlphabetic(element)) {
                // Handle alphabetic strings - convert to uppercase
                alphabets.add(element.toUpperCase());
                // Extract individual characters for concat_string
                for (char c : element.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allAlphabets.append(Character.toUpperCase(c));
                    }
                }
            } else {
                // Handle special characters (single char or multi-char string)
                specialCharacters.add(element);
            }
        }

        // Build concat_string: reverse and apply alternating caps
        String concatString = buildConcatString(allAlphabets.toString());

        ApiResponse response = new ApiResponse();
        response.setSuccess(true);
        response.setUserId(USER_ID);
        response.setEmail(EMAIL);
        response.setRollNumber(ROLL_NUMBER);
        response.setEvenNumbers(evenNumbers);
        response.setOddNumbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecialCharacters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcatString(concatString);
        return response;
    }

    /**
     * Check if a string represents a number (including multi-digit)
     */
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Check if a string contains only alphabetic characters
     */
    private boolean isAlphabetic(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return str.matches("[a-zA-Z]+");
    }

    /**
     * Build concat string: reverse alphabets and apply alternating caps
     */
    private String buildConcatString(String alphabets) {
        if (alphabets.isEmpty()) {
            return "";
        }

        // Reverse the string
        String reversed = new StringBuilder(alphabets).reverse().toString();

        // Apply alternating caps: first upper, second lower, etc.
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }

        return result.toString();
    }
}
