package Repository;

import Exception.ParkingSystemException;
import Model.ParkingSlot;

public class ParkingSlotRepository
        extends GenericRepository<ParkingSlot> {

    @Override
    public ParkingSlot findById(String id) {

        for (ParkingSlot slot : items) {

            if (slot.GetSlotId().equals(id)) {
                return slot;
            }
        }

        throw new ParkingSystemException(
                "Slot ID " + id + " not found!"
        );
    }

    @Override
    public void delete(String id) {

        ParkingSlot slot = findById(id);
        items.remove(slot);
    }

    @Override
    public void update(String id,
                       ParkingSlot newSlot) {

        ParkingSlot slot = findById(id);

        slot.SetOccupied(
                newSlot.IsOccupied());

        slot.SetVehicle(
                newSlot.GetVehicle());
    }
}