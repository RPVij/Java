public class Main {
    public static void main(String[] args) {
        System.out.println(getDurationString(3945));
        System.out.println(getDurationString(65, 60));
    }

    public static String getDurationString(int seconds){
        if (seconds<0){
            return "INVALID DURATION";
        }
        return seconds/3600 + "h " + (seconds%3600)/60 + "m " +  (seconds%3600)%60 + "s";
    }

    public static String getDurationString(int minutes, int seconds){
        if (seconds<0 || minutes<0 || seconds>59){
            return "INVALID DURATION";
        }
        return getDurationString(minutes*60 +  seconds);
    }
}
