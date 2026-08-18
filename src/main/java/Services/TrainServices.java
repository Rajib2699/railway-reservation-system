package Services;

import Entities.Seat;
import Entities.Train;
import Enums.BerthType;
import Enums.SeatType;
import RepositoryImplement.InMemoryTrainRepository;

import java.util.ArrayList;
import java.util.List;

public class TrainServices {
   private final InMemoryTrainRepository inMemoryTrainRepository;
    public TrainServices() {
        this.inMemoryTrainRepository = new InMemoryTrainRepository();

        inMemoryTrainRepository.saveTrain(
                new Train(
                        "T101",
                        "Darjeeling Express",
                        "Kolkata",
                        "Siliguri",
                        createSeats()
                ));

        inMemoryTrainRepository.saveTrain(
                new Train(
                        "T102",
                        "North Bengal Express",
                        "Kolkata",
                        "Siliguri",
                        createSeats()

                ));

        inMemoryTrainRepository.saveTrain(
                new Train(
                        "T103",
                        "Kanchankanya Express",
                        "Sealdah",
                        "Alipurduar",
                        createSeats()
                ));

        inMemoryTrainRepository.saveTrain(
                new Train(
                        "T104",
                        "Shatabdi Express",
                        "Kolkata",
                        "Durgapur",
                         createSeats()
                ));

        inMemoryTrainRepository.saveTrain(
                new Train(
                        "T105",
                        "Vande Bharat Express",
                        "Howrah",
                        "Patna",
                        createSeats()
                ));

        inMemoryTrainRepository.saveTrain(
                new Train(
                        "T106",
                        "Capital Express",
                        "Howrah",
                        "New Delhi",
                        createSeats()
                ));

    }
    private List<Seat> createSeats()
    {
        List<Seat> seats = new ArrayList<>();

        seats.add(new Seat("S1", SeatType.SLEEPER, BerthType.LOWER));
        seats.add(new Seat("S2", SeatType.SLEEPER, BerthType.MIDDLE));
        seats.add(new Seat("S3", SeatType.SLEEPER, BerthType.UPPER));

        seats.add(new Seat("A1", SeatType.AC_3_TIER, BerthType.LOWER));
        seats.add(new Seat("A2", SeatType.AC_3_TIER, BerthType.MIDDLE));
        seats.add(new Seat("A3", SeatType.AC_3_TIER, BerthType.UPPER));

        seats.add(new Seat("B1", SeatType.AC_2_TIER, BerthType.LOWER));
        seats.add(new Seat("B2", SeatType.AC_2_TIER, BerthType.UPPER));

        seats.add(new Seat("G1", SeatType.GENERAL, null));
        seats.add(new Seat("G2", SeatType.GENERAL, null));

        return seats;
    }
    public List<Train> returnTrains(String source,String Destination)
    {
        List<Train> viewTrains=new ArrayList<>();
        viewTrains=inMemoryTrainRepository.returnTrain(source, Destination);
        return viewTrains;

    }

    public List<Seat> viewSeats(String trainId)
    {
        List<Seat>viewUnbookedSeats=new ArrayList<>();
        Train train =
                inMemoryTrainRepository
                        .findTrainById(trainId);

            if(train==null)
            {

                return null;
            }
            for(Seat seats:train.getSeats())
            {
                if(!seats.isBooked())
                    viewUnbookedSeats.add(seats);
            }

        return viewUnbookedSeats;
    }
public Train findTrainById(String trainId)
{
    Train train=inMemoryTrainRepository
            .findTrainById(trainId);
    if(train==null)
    {

        return null;
    }
    return train;
}



}

