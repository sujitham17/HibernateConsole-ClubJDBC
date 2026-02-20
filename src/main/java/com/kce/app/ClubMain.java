package com.kce.app;

import java.sql.Date;

import com.kce.bean.EventRegistration;
import com.kce.bean.Member;
import com.kce.service.ClubService;

public class ClubMain {

    public static void main(String[] args) {

        try {
            ClubService service = new ClubService();

            Member m = new Member();
            m.setMemberID("MB3007");
            m.setFullName("Sujitha");
            m.setAge(22);
            m.setGender("FEMALE");
            m.setPrimarySport("YOGA");
            m.setMobile("9876543210");
            m.setEmail("sujitha@gmail.com");

            System.out.println(service.registerNewMember(m)
                    ? "Member Added"
                    : "Member Exists");

            EventRegistration r = new EventRegistration();
            r.setRegistrationID(1);
            r.setMemberID("MB3007");
            r.setEventName("Morning Yoga");
            r.setSportType("YOGA");
            r.setEventDate(new Date(System.currentTimeMillis()));
            r.setSessionSlot("06:00-07:00");
            r.setVenue("Community Hall");
            r.setRegistrationDate(new Date(System.currentTimeMillis()));

            System.out.println(service.registerMemberForEvent(r)
                    ? "Event Registered"
                    : "Event Failed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
