package com.aninga.aninga_backend.tracking.repository;

import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.tracking.model.UserMediaEntry;
import com.aninga.aninga_backend.user.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserMediaEntryRepository extends JpaRepository<UserMediaEntry,Long> {

    List<UserMediaEntry> findByUser (User user);

    Optional<UserMediaEntry> findByUserAndMedia (User user, Media media);

    boolean existsByUserAndMedia (User user, Media media);

    Optional<UserMediaEntry> findByIdAndUser (Long id, User user);
}
