package Model;

public class ParkingTicket {
    private String ticketId;
    private Vehicle vehicle;
    private long checkInTime;
    private long checkOutTime;
    public String getTicketId()
    {
         return ticketId;
    }
    public Vehicle getVehicle()
    {
        return vehicle;
    }
    public long getCheckInTime()
    {
        return  checkInTime;
    }
    public long getCheckOutTime()
    {
        return  checkOutTime;
    }

    public void setCheckOutTime(long checkOutTime)
    {
        this.checkOutTime = checkOutTime;
    }
    public ParkingTicket(String ticketId,
                         Vehicle vehicle,
                         long checkInTime)
    {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.checkInTime = checkInTime;
    }
    public long getParkingHours() {

        return (checkOutTime - checkInTime)
                / (1000 * 60 * 60);
    }

}
