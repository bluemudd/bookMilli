package com.example.bookmilli;


import com.example.bookmilli.domain.booking.application.BookingService;
import com.example.bookmilli.domain.booking.dao.SeatRepo;
import com.example.bookmilli.domain.booking.dao.UserRepo;
import com.example.bookmilli.domain.booking.domain.Seat;
import com.example.bookmilli.domain.booking.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@SpringBootTest
public class BookingServiceTests {

    @Autowired
    private BookingService bookingService;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private SeatRepo seatRepo;

    @BeforeEach
    void setUp() {



        makeUsers(100);
//        makeSeats(1);

    }

    void makeUsers(int userNo){
        List<User> users = new ArrayList<>();
        for(int i = 0; i < userNo; i++){
            String userName = UUID.randomUUID().toString();
            String email = UUID.randomUUID().toString();
            String password = UUID.randomUUID().toString();

            User user = User.createUser(userName, email, password);

        }
        userRepo.saveAll(users);
    }



}
