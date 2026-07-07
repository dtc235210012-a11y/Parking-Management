package Repository;

import Exception.TicketNotFoundException;
import Model.ParkingTicket;

public class ParkingTicketRepository
        extends GenericRepository<ParkingTicket> {

    @Override
    public ParkingTicket findById(String id) {

        for (ParkingTicket ticket : items) {

            if (ticket.getTicketId().equals(id)) {
                return ticket;
            }
        }

        throw new TicketNotFoundException(
                "Ticket ID " + id + " not found!"
        );
    }

    @Override
    public void delete(String id) {

        ParkingTicket ticket = findById(id);
        items.remove(ticket);
    }

    @Override
    public void update(String id,
                       ParkingTicket newTicket) {

        ParkingTicket ticket = findById(id);

        ticket.setCheckOutTime(
                newTicket.getCheckOutTime());
    }
}