package se.sprinto.hakan.chatapp;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sprinto.hakan.chatapp.model.User;
import se.sprinto.hakan.chatapp.repository.UserRepository;
import se.sprinto.hakan.chatapp.service.UserService;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserService userService;

    @Test
    public void findByUsername() {

        User user = new User("user","password123");
        when(userRepository.findByUsernameAndPassword("user","password123")).thenReturn(user);

        User result = userService.login("user","password123");

        Assertions.assertNotNull(result);

        Assertions.assertEquals("user",result.getUsername());

        verify(userRepository).findByUsernameAndPassword("user","password123");

    }

    @Test
    public void UsernameNotFound() {

        when(userRepository.findByUsernameAndPassword("unknown","0000")).thenReturn(null);

        User result = userService.login("unknown","0000");
        Assertions.assertNull(result);

        verify(userRepository).findByUsernameAndPassword("unknown","0000");

    }




}
