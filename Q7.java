import java.util.Date; //Class containing current time information

public class Q7 {
    public static void main(String[] args) {
        java.time.LocalDate date = java.time.LocalDate.now();
        java.time.LocalTime time = java.time.LocalTime.now();
        java.time.LocalDateTime year = java.time.LocalDateTime.now();
        System.out.println(date); //get only current date
        System.out.println(time); //to get current time only
        System.out.println(year.getYear()); //to get current year only
    }
}
