package com.sunidhi.bfhlapi.controller;

import com.sunidhi.bfhlapi.dto.RequestDTO;
import com.sunidhi.bfhlapi.dto.ResponseDTO;
import com.sunidhi.bfhlapi.service.BFHLService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BFHLController {

    @Autowired
    private BFHLService bfhlService;

    @PostMapping("/bfhl")
    public ResponseDTO processData(@RequestBody RequestDTO request) {
        return bfhlService.processData(request);
    }
    @GetMapping("/health")
    public String health() {
    return "OK";
}
}