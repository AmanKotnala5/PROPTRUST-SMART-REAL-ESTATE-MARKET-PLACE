package com.proptrust.service;

import com.proptrust.dto.DuplicateCheckResultDto;
import com.proptrust.dto.DuplicateFlagDto;
import com.proptrust.entity.DuplicateStatus;
import com.proptrust.entity.Property;

import java.util.List;

public interface DuplicateDetectionService {
    DuplicateCheckResultDto checkForDuplicates(Property newProperty);
    void processDuplicateCheck(Property property);
    List<DuplicateFlagDto> getPendingDuplicateFlags();
    void resolveDuplicateFlag(Long flagId, DuplicateStatus resolutionStatus);
}
