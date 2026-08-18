package Entities;

import java.util.Date;
import java.util.List;

public class Ticket
{
    private final String ticketId;
    private User user;
    private String Source;
    private String Destination;
    private Date DateOfTravel;
    private Train train;
    private List<Passenger> passengers;
    private List<Seat> seats;
    public Ticket(
            String ticketId,
            User user,
            Train train,
            List<Passenger> passengers,
            List<Seat> seats)
    {
        this.ticketId = ticketId;
        this.user = user;
        this.train = train;
        this.passengers = passengers;
        this.seats = seats;
    }

    public String getTicketId()
    {
        return ticketId;
    }

    public User getUser()
    {
        return user;
    }

    public Train getTrain()
    {
        return train;
    }

    public List<Passenger> getPassengers()
    {
        return passengers;
    }

    public List<Seat> getSeats()
    {
        return seats;
    }

    @Override
    public String toString()
    {
        return "Ticket ID: " + ticketId +
                "\nTrain: " + train.getTrainId() +
                "\nPassengers: " + passengers +
                "\nSeats: " + seats;
    }

}