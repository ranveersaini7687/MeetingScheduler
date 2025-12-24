package com.example;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

@Slf4j
public class MeetingScheduler implements Scheduler {
    private final Map<String, Room> rooms;
    private final Map<String, Meeting> meetings;
    private final RoomSearch roomSearch;

    public MeetingScheduler(Map<String, Room> rooms, RoomSearch roomSearch) {
        this.rooms = rooms;
        this.meetings = new HashMap<>();
        this.roomSearch = roomSearch;
    }

    @Override
    public Room scheduleMeeting(String meetingId, int startTime, int endTime, int requiredCapacity) {
        Meeting meeting = new Meeting(meetingId, startTime, endTime);

        Room bestRoom = roomSearch.findRoom(rooms.values().stream().toList(), startTime, endTime, requiredCapacity);
        if (bestRoom == null) {
            log.info("No room found for meeting id {}", meetingId);
            return null;
        } else {
            log.info("Room found : {} for meeting id {}", bestRoom.getRoomId(), meetingId);
        }

        meeting.setRoomId(bestRoom.getRoomId());
        bestRoom.addMeeting(meeting);
        meetings.put(meetingId, meeting);
        return bestRoom;
    }

    public void addMeeting(Meeting meeting) {
        meetings.put(meeting.getRoomId(), meeting);
    }
}
