public class EnhancedSwitch {
    public static void main(String[] args) {
        int switchValue = 0;
        switch (switchValue) {
            case 1 -> System.out.println("Value was 1");
            case 2 -> System.out.println("Value was 2");
            case 3, 4, 5 -> {
                System.out.println("Value was a 3, a 4, or a 5");
                System.out.println("Actually it was a " + switchValue);
            }
            default -> System.out.println("Was not 1, 2, 3, 4, or 5");
        }

        String month = "Oct";
        System.out.println("Month " + month + " is in " + getQuarter(month) + " quarter.");
    }

    public static String getQuarter(String month) {
        return switch (month) {
            case "Jan", "Feb", "Mar" -> "1st";
            case "Apr", "May", "Jun" -> "2nd";
            case "Jul", "Aug", "Sep" -> "3rd";
            case "Oct", "Nov", "Dec" -> "4th";
            default -> {
                yield month + " is BAD.";
            }
        };
    }
}
