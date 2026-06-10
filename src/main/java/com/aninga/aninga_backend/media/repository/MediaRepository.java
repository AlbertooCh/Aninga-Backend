package com.aninga.aninga_backend.media.repository;

import com.aninga.aninga_backend.media.model.Media;
import com.aninga.aninga_backend.media.model.MediaType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MediaRepository extends JpaRepository<Media, Integer> {

  Optional<Media> findByMalIDAndMediaType(int malID, MediaType mediaType);

  boolean existsByMalIDAndMediaType(int malID, MediaType mediaType);

}
