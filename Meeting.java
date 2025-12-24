package com.example;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Meeting {
    private String meetingId;
    private int startTime;
    private int endTime;
    private String roomId;

    public Meeting(String meetingId, int startTime, int endTime) {
        this.meetingId = meetingId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}
