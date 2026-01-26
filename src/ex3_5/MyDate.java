package ex3_5;
public class MyDate {
    private int year;
    private int month;
    private int day;

    public static String[] MONTHS = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", 
                                     "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    public static int[] DAYS_IN_MONTHS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    
    public MyDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    
    public String toString() {
        return day + " " + MONTHS[month - 1] + " " + year;
    }

    public MyDate nextDay() {
        int maxDay = DAYS_IN_MONTHS[month - 1];
        if (month == 2 && isLeapYear(year)) {
            maxDay = 29;
        }

        if (++day > maxDay) {
            day = 1;
            if (++month > 12) {
                month = 1;
                year++;
            }
        }
        return this;
    }

    
    public MyDate nextMonth() {
        if (++month > 12) {
            month = 1;
            year++;
        }
        
        int maxDay = (month == 2 && isLeapYear(year)) ? 29 : DAYS_IN_MONTHS[month - 1];
        if (day > maxDay) {
            day = maxDay;
        }
        return this;
    }

    
    public MyDate nextYear() {
        year++;
        
        if (month == 2 && day == 29 && !isLeapYear(year)) {
            day = 28;
        }
        return this;
    }
}