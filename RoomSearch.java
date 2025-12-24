package com.example;

import java.util.List;

public interface RoomSearch {
    Room findRoom(List<Room> rooms, int start, int end, int requiredCapacity);
}
