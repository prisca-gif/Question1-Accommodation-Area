public class GymArea implements Area {
    private int occupants = 0;
    private final boolean[] lights = new boolean[4]; // 1..3 used

    @Override
    public String getName() { return "Gym Area"; }

    @Override
    public int getOccupants() { return occupants; }

    @Override
    public void addOccupants(int n) { if (n > 0) occupants += n; }

    @Override
    public void removeOccupants(int n) { if (n > 0) occupants = Math.max(0, occupants - n); }

    @Override
    public boolean getLight(int index) { validateIndex(index); return lights[index]; }

    @Override
    public void setLight(int index, boolean on) { validateIndex(index); lights[index] = on; }

    private void validateIndex(int index) {
        if (index < 1 || index > 3) throw new IllegalArgumentException("Light index must be 1..3");
    }

    @Override
    public String status() {
        return String.format("%s - Occupants: %d, Lights: [%s]",
                getName(), occupants,
                String.format("%d:%s %d:%s %d:%s",
                        1, lights[1] ? "ON" : "OFF",
                        2, lights[2] ? "ON" : "OFF",
                        3, lights[3] ? "ON" : "OFF"));
    }
}
