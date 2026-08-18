package Entities;

import java.util.List;

public class Train
{
    private final String trainName;
    private final String trainId;
    private final String source;
    private final String destination;
    private final List<Seat> seats;

    public Train(
            String trainId,
            String trainName,
            String source,
            String destination,List<Seat>seats)
    {
        this.trainId = trainId;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.seats=seats;
    }

    public String getTrainId()
    {
        return trainId;
    }

    public String getTrainName()
    {
        return trainName;
    }

    public String getSource()
    {
        return source;
    }

    public String getDestination()
    {
        return destination;
    }
    public List<Seat>getSeats()
    {
        return seats;
    }
    @Override
    public String toString()
    {
        return "Train ID: " + trainId +
                ", Train Name: " + trainName +
                ", Source: " + source +
                ", Destination: " + destination;
    }

}


