package com.example;

import java.util.List;

public class MinimumSpillageStrategy implements RoomSearch {

    @Override
    public Room findRoom(List<Room> rooms, int start, int end, int requiredCapacity) {
        Room bestRoom = null;
        int minimumSpillage = Integer.MAX_VALUE;

        for (Room room : rooms) {
            if (room.getRoomCapacity() < requiredCapacity) {
                continue;
            }

            Integer prev = room.getBookings().floorKey(start);
            Integer next = room.getBookings().ceilingKey(start);
            int freeStart = prev == null ? 0 : room.getBookings().get(prev);
            int freeEnd = next == null ? 24 : next;

            if (prev != null && room.getBookings().get(prev) > start) {
                continue;
            }

            if (next != null && end > next) {
                continue;
            }

            int spillage = (freeEnd - freeStart) - (end - start);

            if (spillage < minimumSpillage) {
                minimumSpillage = spillage;
                bestRoom = room;
            }
        }

        return bestRoom;
    }
}
