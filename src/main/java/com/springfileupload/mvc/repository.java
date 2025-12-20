package com.springfileupload.mvc;

import com.springfileupload.domain.Attachment;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface repository extends JpaRepository<Attachment, Long> {

    void save(Attachment attachment);
}
