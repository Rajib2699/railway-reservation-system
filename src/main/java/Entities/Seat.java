package Entities;

import Enums.BerthType;
import Enums.SeatType;

public class Seat
{
    private final String seatNumber;
    private final SeatType seatType;
    private final BerthType berthType;
    private boolean booked;
    public Seat(
            String seatNumber,
            SeatType seatType,
            BerthType berthType)
    {
        this.seatNumber = seatNumber;
        this.seatType = seatType;
        this.berthType = berthType;
        this.booked = false;
    }

    public String getSeatNumber()
    {
        return seatNumber;
    }

    public SeatType getSeatType()
    {
        return seatType;
    }

    public BerthType getBerthType()
    {
        return berthType;
    }

    public boolean isBooked()
    {
        return booked;
    }

    public void setBooked(boolean booked)
    {
        this.booked = booked;
    }
    @Override
    public String toString()
    {
        return "Seat Number: " + seatNumber +
                ", Seat Type: " + seatType +
                ", Berth Type: " + berthType;

    }

}