package Services;

import Entities.*;
import Enums.BerthType;
import Enums.SeatType;
import RepositoryImplement.InMemoryTicketRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.PatternSyntaxException;

public class BookingServices {
    private final InMemoryTicketRepository inMemoryTicketRepository;
    private final TrainServices trainServices;

    public BookingServices(TrainServices trainServices) {
        this.inMemoryTicketRepository = new InMemoryTicketRepository();
        this.trainServices = trainServices;

    }

    public Ticket bookTicket(User user, String trainId, SeatType seatType) {

        Train train = trainServices.findTrainById(trainId);
        //int numberOfPassenger=user.getPassengers().size();

        int calculateSeatRequired = calculateSeatRequired(user);
        if (calculateSeatRequired == 0) {
            System.out.println("At least one adult passenger required");
            return null;
        }
        int calculateAvailableSeat = calculateAvailableSeat(train, seatType);
        if (calculateAvailableSeat < calculateSeatRequired) {
            System.out.println("No seats available");
            return null;
        }
        List<Seat> getAvailableSeats = getAvailableSeat(train, seatType);
        List<Seat> bookedSeats = allocateSeats(user, getAvailableSeats);

        String ticketId =
                generateTicketId();

        Ticket ticket =
                new Ticket(
                        ticketId,
                        user,
                        train,
                        user.getPassengers(),
                        bookedSeats
                );

        inMemoryTicketRepository
                .saveTicket(ticket);

        return ticket;

    }

    private int calculateSeatRequired(User user) {
        int seatRequired = 0;
        for (Passenger passenger : user.getPassengers()) {
            if (passenger.getAge() >= 5) {
                seatRequired += 1;
            }
        }
        return seatRequired;
    }
    private String generateTicketId()
    {
        return "TKT" +
                (100000 +
                        (int)(Math.random() * 900000));
    }
    private Seat findNearestSeat(
            List<Seat> bookedSeats,
            List<Seat> getAvailableSeats) {
        Seat bestSeat = null;

        int bestDistance =
                Integer.MAX_VALUE;

        for (Seat familySeat : bookedSeats) {
            int familySeatIndex =
                    getSeatIndex(
                            familySeat
                    );

            int currentMinimumDistance =
                    Integer.MAX_VALUE;

            Seat currentBestSeat =
                    null;

            for (Seat availableSeat :
                    getAvailableSeats) {
                if (availableSeat.isBooked()) {
                    continue;
                }

                int availableSeatIndex =
                        getSeatIndex(
                                availableSeat
                        );

                int distance =
                        Math.abs(
                                familySeatIndex
                                        -
                                        availableSeatIndex
                        );

                if (distance
                        < currentMinimumDistance) {
                    currentMinimumDistance =
                            distance;

                    currentBestSeat =
                            availableSeat;
                } else if (distance
                        > currentMinimumDistance) {
                    break;
                }
            }

            if (currentMinimumDistance
                    < bestDistance) {
                bestDistance =
                        currentMinimumDistance;

                bestSeat =
                        currentBestSeat;
            }
        }

        return bestSeat;
    }

    private int calculateAvailableSeat(Train train, SeatType seatType) {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : train.getSeats()) {
            if (!seat.isBooked()
                    &&
                    seat.getSeatType() == seatType) {

                availableSeats.add(seat);
            }
        }
        return availableSeats.size();
    }

    private int getSeatIndex(
            Seat seat) {
        return Integer.parseInt(
                seat.getSeatNumber()
                        .substring(1)
        );
    }

    private List<Seat> getAvailableSeat(Train train, SeatType seatType) {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : train.getSeats()) {
            if (!seat.isBooked()
                    &&
                    seat.getSeatType() == seatType) {

                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }

    private List<Seat> allocateSeats(User user, List<Seat> getAvailableSeats) {
        List<Seat> bookedSeat = new ArrayList<>();
        Seat familyAnchorSeat = null;
        List<Passenger> passengers =
                new ArrayList<>(
                        user.getPassengers()
                );
        passengers.sort(
                (p1, p2) ->
                        Integer.compare(
                                p2.getAge(),
                                p1.getAge()
                        )
        );
        for (Passenger passenger : passengers) {
            if (passenger.getAge() < 5)
                continue;
            else if (passenger.getAge() >= 65) {
                Seat seatAllocated = null;
                for (Seat seat : getAvailableSeats) {
                    if (!seat.isBooked() && seat.getBerthType() == BerthType.LOWER) {
                        seatAllocated = seat;
                        break;
                    }
                }
                if (seatAllocated == null) {
                    if (bookedSeat.isEmpty()) {
                        for (Seat seat : getAvailableSeats) {
                            if (!seat.isBooked()) {
                                seatAllocated = seat;
                                break;
                            }
                        }
                    } else {
                        seatAllocated =
                                findNearestSeat(
                                        bookedSeat,
                                        getAvailableSeats
                                );
                    }
                }

                if(seatAllocated == null)
                {
                    throw new IllegalStateException(
                            "No seat could be allocated"
                    );
                }
                if (seatAllocated != null) {
                    seatAllocated.setBooked(true);
                    bookedSeat.add(seatAllocated);

                }
            } else {
                Seat seatAllocated=null;
                if (bookedSeat.isEmpty()) {
                    for (Seat seat : getAvailableSeats) {
                        if (!seat.isBooked()) {
                            seat.setBooked(true);
                           seatAllocated=seat;
                            break;
                        }
                    }
                } else {
                    Seat nearestSeat =
                            findNearestSeat(
                                    bookedSeat,
                                    getAvailableSeats
                            );

                    if (nearestSeat != null) {
                        nearestSeat.setBooked(true);

                       seatAllocated=nearestSeat;
                    }
                }
                if(seatAllocated == null)
                {
                    throw new IllegalStateException(
                            "No seat could be allocated"
                    );
                }

                bookedSeat.add(seatAllocated);
            }


        }

        return bookedSeat;


    }
}