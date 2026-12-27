class Solution {
    public String trafficSignal(int timer) {
        String go ="Green";
        String wait ="Orange";
        String stop ="Red";

        String invalid = "Invalid";

        if(timer == 0) return go;
        else if(timer ==30) return wait;
        else if (timer > 30 && timer <=90) return stop;
        return invalid;
    }
}