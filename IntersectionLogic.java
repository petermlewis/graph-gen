import java.util.ArrayList;

public class IntersectionLogic {
    private Node[] mapOfCoords;

    public IntersectionLogic(Node[] mapOfCoords) {
        this.mapOfCoords = mapOfCoords;
    }

    public boolean isGoingToIntersect(int nodeA, int nodeB, int nodeC, int nodeD) {
        double x1 = mapOfCoords[nodeA].getX();
        double y1 = mapOfCoords[nodeA].getY();
        double x2 = mapOfCoords[nodeB].getX();
        double y2 = mapOfCoords[nodeB].getY();
        double x3 = mapOfCoords[nodeC].getX();
        double y3 = mapOfCoords[nodeC].getY();
        double x4 = mapOfCoords[nodeD].getX();
        double y4 = mapOfCoords[nodeD].getY();

        // Compute denominator
        double denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);
        if (Math.abs(denom) < 1e-10) {
            return false; // Parallel or collinear
        }

        // Compute intersection point (px, py)
        double px = ((x1 * y2 - y1 * x2) * (x3 - x4) - (x1 - x2) * (x3 * y4 - y3 * x4)) / denom;
        double py = ((x1 * y2 - y1 * x2) * (y3 - y4) - (y1 - y2) * (x3 * y4 - y3 * x4)) / denom;

        // Check if point is on both segments
        if (isOnSegment(x1, y1, x2, y2, px, py) && isOnSegment(x3, y3, x4, y4, px, py)) {
            // If it matches any endpoint, consider it non-intersecting
            if (isEndpoint(px, py, x1, y1, x2, y2, x3, y3, x4, y4)) {
                return false;
            }
            return true;
        }

        return false;
    }

    private boolean isOnSegment(double x1, double y1, double x2, double y2, double px, double py) {
        return px >= Math.min(x1, x2) - 1e-10 && px <= Math.max(x1, x2) + 1e-10 &&
                py >= Math.min(y1, y2) - 1e-10 && py <= Math.max(y1, y2) + 1e-10;
    }

    private boolean isEndpoint(double px, double py, double... coords) {
        for (int i = 0; i < coords.length; i += 2) {
            if (Math.abs(px - coords[i]) < 1e-10 && Math.abs(py - coords[i + 1]) < 1e-10) {
                return true;
            }
        }
        return false;
    }
}