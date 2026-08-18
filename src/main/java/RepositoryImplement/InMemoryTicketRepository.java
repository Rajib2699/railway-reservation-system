package RepositoryImplement;

import Entities.Ticket;
import Entities.Train;
import Repository.TicketRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InMemoryTicketRepository implements TicketRepository{
    private List<Ticket> tickets =new ArrayList<>();

    public void saveTicket(
            Ticket ticket)
        {
            tickets.add(ticket);
        }



}
