public class Quiz1 {
    public String formulaTwo(int x, int y) {
        if (x < 90 || y < 60) {
            return "LOW";
        } else if (x >= 140 || y >= 90) {
            return "HIGH";
        } else if (x >= 120 || y >= 80) {
            return "AT_RISK";
        } else {
            return "NORMAL";
        }
    }
}