package com.proptrust.scheduler;

import com.proptrust.entity.AvailabilityStatus;
import com.proptrust.entity.NotificationType;
import com.proptrust.entity.Property;
import com.proptrust.repository.PropertyRepository;
import com.proptrust.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class ListingExpiryScheduler {

    private static final Logger log = LoggerFactory.getLogger(ListingExpiryScheduler.class);

    private final PropertyRepository propertyRepository;
    private final NotificationService notificationService;

    public ListingExpiryScheduler(PropertyRepository propertyRepository,
                                  NotificationService notificationService) {
        this.propertyRepository = propertyRepository;
        this.notificationService = notificationService;
    }

    // Runs every 12 hours to expire listings past their 30-day window
    @Scheduled(fixedRate = 43200000, initialDelay = 10000)
    @Transactional
    public void processExpiredListings() {
        log.info("Running automatic property listing expiry check...");
        LocalDateTime now = LocalDateTime.now();
        List<Property> expiredCandidates = propertyRepository.findByAvailabilityStatusAndExpiresAtBefore(
                AvailabilityStatus.AVAILABLE, now);

        int count = 0;
        for (Property p : expiredCandidates) {
            p.setAvailabilityStatus(AvailabilityStatus.EXPIRED);
            propertyRepository.save(p);
            count++;

            // Send notification to owner
            notificationService.createNotification(
                    p.getOwner(),
                    "Listing Expired: " + p.getTitle(),
                    "Your listing has reached its 30-day active window and has been temporarily removed from public search. Go to your Owner Dashboard and click 'Confirm Availability' to reactivate it.",
                    NotificationType.EXPIRY,
                    p.getId()
            );
        }

        if (count > 0) {
            log.info("Expired {} property listings and notified owners.", count);
        } else {
            log.info("No expired listings found.");
        }
    }
}
