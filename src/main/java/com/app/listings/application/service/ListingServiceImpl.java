package com.app.listings.application.service;

import com.app.listings.domain.entity.Listing;
import com.app.listings.domain.entity.User;
import com.app.listings.domain.repository.ListingRepository;
import com.app.listings.domain.repository.UserRepository;
import com.app.listings.web.dto.ListingRequestDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class ListingServiceImpl implements ListingService {

    private final ListingRepository listingRepository;
    private final UserRepository userRepository;

    public ListingServiceImpl(
            ListingRepository listingRepository,
            UserRepository userRepository
    ) {
        this.listingRepository = listingRepository;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public Listing create(Long ownerId, ListingRequestDto dto) {
        User owner = userRepository.getReferenceById(ownerId);

        Listing listing = new Listing()
                .withTitle(dto.getTitle())
                .withDescription(dto.getDescription())
                .withPrice(dto.getPrice())
                .withCategory(dto.getCategory())
                .withCreationDate(Instant.now().truncatedTo(ChronoUnit.MICROS))
                .withActive(true)
                .withOwner(owner);

        return listingRepository.save(listing);
    }

    @Override
    public Listing findById(Long id, Long requestingUserId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void update(Long id, Long requestingUserId, Object dto) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void delete(Long id, Long requestingUserId) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}