package com.sunidhi.bfhlapi.service;

import com.sunidhi.bfhlapi.dto.RequestDTO;
import com.sunidhi.bfhlapi.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO processData(RequestDTO request) {

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        int sum = 0;
        StringBuilder letters = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                int num = Integer.parseInt(item);

                sum += num;

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                letters.append(item);

            } else {

                specialCharacters.add(item);

            }
        }

        String reversed = letters.reverse().toString();

        StringBuilder concat = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            if (i % 2 == 0) {
                concat.append(Character.toUpperCase(reversed.charAt(i)));
            } else {
                concat.append(Character.toLowerCase(reversed.charAt(i)));
            }

        }

        ResponseDTO response = new ResponseDTO();

        response.setSuccess(true);
response.setUser_id("sunidhi_aggarwal_07102005");
response.setEmail("sunidhi07@gmail.com");
response.setRoll_number("2310991300");
        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(concat.toString());

        return response;
    }
}