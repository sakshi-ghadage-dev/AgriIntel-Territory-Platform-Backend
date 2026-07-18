package com.agro.agroplatform.service;

import com.agro.agroplatform.dto.request.DealerRequest;
import com.agro.agroplatform.dto.response.DealerResponse;

import java.util.List;

public interface DealerService {

    List<DealerResponse> getAllDealers();

    DealerResponse getDealerById(Long id);

    List<DealerResponse> getMyDealers(String officerEmail);

    DealerResponse getMyDealerById(Long id, String officerEmail);

    DealerResponse createDealer(DealerRequest request, String officerEmail);

    DealerResponse updateDealer(Long id, DealerRequest request, String officerEmail);

    void deleteDealer(Long id, String officerEmail);
}
