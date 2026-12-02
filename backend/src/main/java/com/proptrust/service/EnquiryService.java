package com.proptrust.service;

import com.proptrust.dto.EnquiryRequestDto;
import com.proptrust.dto.EnquiryResponseDto;
import com.proptrust.entity.EnquiryStatus;

import java.util.List;

public interface EnquiryService {
    EnquiryResponseDto sendEnquiry(EnquiryRequestDto request);
    List<EnquiryResponseDto> getUserEnquiries();
    List<EnquiryResponseDto> getOwnerPropertyEnquiries();
    EnquiryResponseDto respondToEnquiry(Long enquiryId, String reply, EnquiryStatus newStatus);
}
