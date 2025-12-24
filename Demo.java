package com.example;

import java.util.HashMap;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        Room room1 = new Room("R1", 10);
        Map<String, Room> rooms = new HashMap<>();
        rooms.put(room1.getRoomId(), room1);
        Scheduler scheduler = new MeetingScheduler(rooms, new MinimumSpillageStrategy());
        scheduler.scheduleMeeting("M1", 9, 10, 11);
        scheduler.scheduleMeeting("M2", 9, 10, 10);
        scheduler.scheduleMeeting("M3", 14, 16, 10);
        scheduler.scheduleMeeting("M4", 11, 12, 10);
        scheduler.scheduleMeeting("M5", 9, 11, 10);
        scheduler.scheduleMeeting("M6", 10, 14, 10);
    }
}
