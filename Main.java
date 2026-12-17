public class CombinedTable {
    private SingleTable t1;
    private SingleTable t2;

    public CombinedTable(SingleTable t1, SingleTable t2) {
        this.t1 = t1;
        this.t2 = t2;
    }

    public boolean canSeat(int numPeople) {
        int totalSeats = t1.getNumSeats() + t2.getNumSeats() - 2;
        return numPeople <= totalSeats;
    }

    public double getDesirability() {
        double avgView = (t1.getViewQuality() + t2.getViewQuality()) / 2.0;
        if (t1.getHeight() == t2.getHeight()) {
            return avgView;
        }
        return avgView - 10.0;
    }
}
