package com.example.bookmilli.domain.booking.domain;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;


    public void reserve() {
        if(this.status == SeatStatus.BOOKED){
            throw new IllegalStateException("Seat is reserved");
        }

        try{
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        this.status = SeatStatus.BOOKED;
    }

    public boolean isAvailable(){
        return this.status == SeatStatus.AVAILABLE;
    }

    public static Seat createSeat(int number) {

        Seat seat = new Seat();
        seat.status = SeatStatus.AVAILABLE;
        seat.seatNumber = String.valueOf(number);

        return seat;
    }
}
