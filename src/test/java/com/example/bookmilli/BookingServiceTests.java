package com.example.bookmilli;


import com.example.bookmilli.domain.booking.application.BookingService;
import com.example.bookmilli.domain.booking.dao.BookingRepo;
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
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
public class BookingServiceTests {

    @Autowired
    private BookingService bookingService;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private SeatRepo seatRepo;
    @Autowired
    private BookingRepo bookingRepo;

    @Test
    void reserveTest() throws InterruptedException {

        userRepo.deleteAll();
        seatRepo.deleteAll();

        makeUsers(100);
        makeSeats(1);

        // 1. 100개의 작업이 끝날 때까지 기다리기 위한 장치
        ExecutorService executorService = Executors.newFixedThreadPool(100);

        // 2. 100개의 작업이 끝날때까지 기다리기 위한 장치
        int threadCount = 100;

        CountDownLatch readyLatch = new CountDownLatch(threadCount);
        CountDownLatch startLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch = new CountDownLatch(threadCount);


        for(int i = 0; i< threadCount; i++){
            Long userId = (long) i+1;
            executorService.submit(() -> {
                readyLatch.countDown();
                try{
                    startLatch.await();
                    bookingService.reserve(userId, 1L);
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    countDownLatch.countDown();
                }
            });
        }

        readyLatch.await();
        startLatch.countDown();
        countDownLatch.await();

        long count = bookingRepo.count();
        System.out.println(count);



    }

    void makeUsers(int userNo){
        List<User> users = new ArrayList<>();
        for(int i = 0; i < userNo; i++){
            String userName = UUID.randomUUID().toString();
            String email = UUID.randomUUID().toString();
            String password = UUID.randomUUID().toString();

            User user = User.createUser(userName, email, password);
            users.add(user);

        }
        userRepo.saveAll(users);
    }

    void makeSeats(int seatNo){
        Seat testSeat = Seat.createSeat(seatNo);

        seatRepo.save(testSeat);
    }



}
