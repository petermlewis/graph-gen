public class NodeIntersection {

    // Orientation function
    static int orientation(Node p, Node q, Node r) {
        double val = (q.getY() - p.getY()) * (r.getX() - q.getX()) -
                (q.getX() - p.getX()) * (r.getY() - q.getY());

        if (val == 0) return 0;  // colinear
        return (val > 0) ? 1 : 2; // 1: clockwise, 2: counterclockwise
    }

    // Check if q lies on segment pr
    static boolean onSegment(Node p, Node q, Node r) {
        return q.getX() <= Math.max(p.getX(), r.getX()) && q.getX() >= Math.min(p.getX(), r.getX()) &&
                q.getY() <= Math.max(p.getY(), r.getY()) && q.getY() >= Math.min(p.getY(), r.getY());
    }

    // Main function to check if segments AB and CD intersect
    static boolean doIntersect(Node A, Node B, Node C, Node D) {
        int o1 = orientation(A, B, C);
        int o2 = orientation(A, B, D);
        int o3 = orientation(C, D, A);
        int o4 = orientation(C, D, B);

        // General case
        if (o1 != o2 && o3 != o4) return true;

        // Special cases
        if (o1 == 0 && onSegment(A, C, B)) return true;
        if (o2 == 0 && onSegment(A, D, B)) return true;
        if (o3 == 0 && onSegment(C, A, D)) return true;
        if (o4 == 0 && onSegment(C, B, D)) return true;

        return false;
    }

}
