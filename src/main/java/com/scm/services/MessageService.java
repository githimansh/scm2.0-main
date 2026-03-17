package com.scm.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.scm.entities.MessageEntity;
import com.scm.repsitories.MessageRepository;  // ✅ Correct import

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;  // ✅ Correct reference

    public MessageEntity save(MessageEntity message) {
        return messageRepository.save(message);
    }
}
