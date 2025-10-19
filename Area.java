public interface Area {
    String getName();
    int getOccupants();
    void addOccupants(int n);
    void removeOccupants(int n);
    boolean getLight(int index); // index 1..3
    void setLight(int index, boolean on);
    String status();
}
