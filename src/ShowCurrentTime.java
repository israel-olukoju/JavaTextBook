public class ShowCurrentTime {
    public static void main (String[] args) {
        // Obtain the total milliseconds since midnight, jan 1, 1970
        long totalMilliseconds = System.currentTimeMillis();
        // Obtain the seconds from the total milliseconds by dividing the totalMilliseconds by 1000
        long totalSeconds = totalMilliseconds / 1000;
        // Compute the current second by using % 60
        long currentSecond = totalSeconds % 60;
        // Obtain the total minute from the total seconds by diving the totalSeconds by 60
        long totalMinutes = totalSeconds / 60;
        // Compute the current minute by using % 60
        long currentMinute = totalMinutes % 60;
        // Obtain the total hour from the total minute by diving the totalMinute by 60
        long totalHour = totalMinutes / 60;
        // Compute the current hour by using % 24
        long currentHour = totalHour % 24; // The format for this time is 24 hr, so to make it 12hr format you change 24 to 12
        // Africa time is +1 hour ahead of the current time, so add + 1 to the currentHour
        long africaCurrentHour = currentHour + 1;


        // Time Display
        System.out.println("The current time is: " + africaCurrentHour + ":" + currentMinute + ":" + currentSecond + " GMT");
        //GMT means Greenwich Mean Time

    }
}
