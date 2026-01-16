package se.sprinto.hakan.chatapp;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sprinto.hakan.chatapp.model.Message;
import se.sprinto.hakan.chatapp.model.User;
import se.sprinto.hakan.chatapp.repository.MessageRepository;
import se.sprinto.hakan.chatapp.service.MessageService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MessageServiceTest {

    @Mock
    private MessageRepository messageRepository;

    @InjectMocks
    private MessageService messageService;

    @Test
    public void getMessages() {

        User user = new User(1L, "hejhej", "password123");
        Message m1 = new Message(user, "Hej!", LocalDateTime.now());

        List<Message> messages = List.of(m1);

        when(messageRepository.findByUserId(1L)).thenReturn(messages);

        List<Message> result = messageService.getMessages(1L);



        Assertions.assertEquals("Hej!", result.get(0).getText());

        Assertions.assertEquals(user, result.get(0).getUser());

        verify(messageRepository).findByUserId(1L);

    }




}
