package com.sunidhi.bfhlapi.service;

import com.sunidhi.bfhlapi.dto.RequestDTO;
import com.sunidhi.bfhlapi.dto.ResponseDTO;

public interface BFHLService {

    ResponseDTO processData(RequestDTO request);

}