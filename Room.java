package com.example;

import lombok.Getter;

import java.util.TreeMap;

@Getter
public class Room {
    private String roomId;
    private int roomCapacity;
    private TreeMap<Integer, Integer> bookings;

    public Room(String roomId, int roomCapacity) {
        this.roomId = roomId;
        this.roomCapacity = roomCapacity;
        this.bookings = new TreeMap<>();
    }

    public void addMeeting(Meeting meeting) {
        this.bookings.put(meeting.getStartTime(), meeting.getEndTime());
    }
}
