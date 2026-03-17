package com.scm.repsitories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.scm.entities.MessageEntity;

public interface MessageRepository extends JpaRepository<MessageEntity, String> {
}
