package io.java.practice.java8features;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DateTimePractice {

    //main classes provided in java 8
    //local date - date without time
    // localtime - time without date
    //localdatetime - date time
    //instance - machine time
    // zonedatetime - date time with zone specific
    //datetimeformatter - formats in specific date time format
    //zoneid - indetifier for zone
    //plusDays -  to add days in date
    //minusMnths -  to reduce months



    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2025, 9, 17);
        LocalTime time = LocalTime.of(10, 10, 10);
        LocalDateTime dateTime = LocalDateTime.of(2025, 9, 17, 10, 45);
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        System.out.println(date);
        System.out.println(time);
        System.out.println(date);
        System.out.println(zonedDateTime);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate = LocalDate.now().format(formatter);
        System.out.println(formattedDate);

        //old date api to new
        Date date1 = new Date();
        Instant instant = date1.toInstant();

        LocalDateTime localDateTime = LocalDateTime.ofInstant(instant, ZoneId.of("Asia/Kolkata"));
        Date date2 = Date.from(localDateTime.atZone(ZoneId.of("Asia/Kolkata")).toInstant());


        //calculate diff between two dates
        LocalDate date3 = LocalDate.of(2025, 9, 17);
        LocalDate date4 = LocalDate.of(2025, 12, 15);
        Period period = Period.between(date3, date4);
        System.out.println(period.getDays());
    }
}
