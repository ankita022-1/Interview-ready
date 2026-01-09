package SystemDesign_Test.ShoppingCart;

import java.util.List;

public class Meeting {
    String meetingId;
    TimeSlot timeSlot;
    List<User> participantsList;
    public Meeting(String meetingId, TimeSlot timeSlot, List<User> participantsList) {
        this.meetingId = meetingId;
        this.timeSlot = timeSlot;
        this.participantsList = participantsList;
    }

    TimeSlot getTimeSlot() {
        return timeSlot;
    }
}
