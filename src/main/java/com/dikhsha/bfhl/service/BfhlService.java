package com.dikhsha.bfhl.service;

import com.dikhsha.bfhl.dto.ApiRequest;
import com.dikhsha.bfhl.dto.ApiResponse;

public interface BfhlService {
    ApiResponse processArray(ApiRequest request);
}
