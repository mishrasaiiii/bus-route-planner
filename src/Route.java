public class Route {
    private final Stop from;
    private final Stop to;
    private final int minutes;

    public Route(Stop from, Stop to, int minutes){
        this.from = from;
        this.to = to;
        this.minutes = minutes;
    }

    public Stop getFrom(){
        return from;
    }

    public Stop getTo(){
        return to;
    }

    public int getMinutes(){
        return minutes;
    }
}
