package com.example;

public interface Scheduler {
    Room scheduleMeeting(String meetingId, int startTime, int endTime, int requiredCapacity);
}
