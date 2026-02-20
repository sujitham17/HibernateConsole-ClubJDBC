package com.kce.bean;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "EVENT_REGISTRATION")
	public class EventRegistration {

	@SequenceGenerator(
	    name = "event_seq",
	    sequenceName = "EVENT_SEQ",
	    allocationSize = 50
	)

	    @Id
	    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "event_seq")
	    private int registrationID;   // 🚫 DO NOT SET MANUALLY

	    private String memberID;
	    private String eventName;
	    private String sportType;
	    private String venue;
	    private String sessionSlot;

	    @Temporal(TemporalType.DATE)
	    private Date eventDate;

	    @Temporal(TemporalType.DATE)
	    private Date registrationDate;

	    private String attendanceStatus;
	    private String resultStatus;

    public int getRegistrationID() { return getRegistrationID(); }
    public void setRegistrationID(int registrationID) { this.registrationID = registrationID; }

    public String getMemberID() { return memberID; }
    public void setMemberID(String memberID) { this.memberID = memberID; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public String getSportType() { return sportType; }
    public void setSportType(String sportType) { this.sportType = sportType; }

    public Date getEventDate() { return eventDate; }
    public void setEventDate(Date eventDate) { this.eventDate = eventDate; }

    public String getSessionSlot() { return sessionSlot; }
    public void setSessionSlot(String sessionSlot) { this.sessionSlot = sessionSlot; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public Date getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(Date registrationDate) { this.registrationDate = registrationDate; }

    public String getAttendanceStatus() { return attendanceStatus; }
    public void setAttendanceStatus(String attendanceStatus) { this.attendanceStatus = attendanceStatus; }

    public String getResultStatus() { return resultStatus; }
    public void setResultStatus(String resultStatus) { this.resultStatus = resultStatus; }
}
