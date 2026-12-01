import java.util.*;

class ExamRoom {

    int n;
    TreeSet<Integer> seats;

    public ExamRoom(int n) {
        this.n = n;
        seats = new TreeSet<>();
    }

    public int seat() {
        // If the room is empty, take seat 0
        if (seats.isEmpty()) {
            seats.add(0);
            return 0;
        }

        int maxDist = seats.first();
        int seatPos = 0;

        Integer prev = null;

        // Check the distance between occupied seats
        for (int curr : seats) {

            if (prev != null) {
                int dist = (curr - prev) / 2;

                if (dist > maxDist) {
                    maxDist = dist;
                    seatPos = prev + dist;
                }
            }

            prev = curr;
        }

        // Check the distance from the last occupied seat to the end
        int lastDist = n - 1 - seats.last();

        if (lastDist > maxDist) {
            seatPos = n - 1;
        }

        seats.add(seatPos);
        return seatPos;
           }

    public void leave(int p) {
//         // Remove the student from seat p
    seats.remove(p);
  }
}