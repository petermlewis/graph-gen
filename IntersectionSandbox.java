import java.security.spec.RSAOtherPrimeInfo;

public class IntersectionSandbox extends Prims{
    private Node[] mapOfCoords;
    private static int[][] adjacencyMatrix;

    public IntersectionSandbox(){
        mapOfCoords = new Node[4];
    }

    //adds 4 points, line AB and line CD

    public void addInitialPoints(){
        //line AB
        Node a = new Node(new double[]{200,700});
        Node b = new Node(new double[]{600,200});

        Node c = new Node(new double[]{100,100});
        Node d = new Node(new double[]{800,800});

        mapOfCoords[0] = a;
        mapOfCoords[1] = b;
        mapOfCoords[2] = c;
        mapOfCoords[3] = d;

        //add to adjacency matrix, 4x4
        adjacencyMatrix = new int[4][4];

        //line ab
        adjacencyMatrix[0][1] = 1;
        adjacencyMatrix[1][0] = 1;

        //line cd- this is one to test intersection of
        //adjacencyMatrix[2][3] = 1;
        //adjacencyMatrix[3][2] = 1;
        
        if (willIntersect(0,1,2,3)){
            System.out.println("THey will intersect RIGHT");
        } else{
            System.out.println("they wont intersect");
            adjacencyMatrix[2][3] = 1;
            adjacencyMatrix[3][2] = 1;
        }

        for (int i=0; i< 4; i++){
            for (int j=0; j<4; j++){
                System.out.print(adjacencyMatrix[i][j]);
            }
            System.out.println();
        }
    }
    
    public boolean willIntersect(int nodeA, int nodeB, int nodeC, int nodeD){
        //coords of Node A
        double aX = mapOfCoords[nodeA].getX();
        double aY = mapOfCoords[nodeA].getY();

        //coords of Node B
        double bX = mapOfCoords[nodeB].getX();
        double bY = mapOfCoords[nodeB].getY();

        //coords of Node C
        double cX = mapOfCoords[nodeC].getX();
        double cY = mapOfCoords[nodeC].getY();

        //coords of Node C
        double dX = mapOfCoords[nodeD].getX();
        double dY = mapOfCoords[nodeD].getY();

        //work out min and max for x and y of bounding box
        double minX = 100000;
        double minXtemp1 = 10000;
        double minXtemp2 = 10000;

        double maxX = 0;
        double maxXtemp1 = 0;
        double maxXtemp2 = 0;

        //work out min
        minXtemp1 = Math.min(aX, bX);
        minXtemp2 = Math.min(cX,dX);

        minX = Math.min(minXtemp1, minXtemp2);

        //work out max
        maxXtemp1 = Math.max(aX, bX);
        maxXtemp2 = Math.max(cX,dX);

        maxX = Math.max(maxXtemp1, maxXtemp2);

        double minY = 100000;
        double minYtemp2 = 10000;
        double minYtemp1 = 1000;

        double maxY = 0;
        double maxYtemp2 = 0;
        double maxYtemp1 = 0;

        //work out min
        minYtemp1 = Math.min(aY, bY);
        minYtemp2 = Math.min(cY,dY);

        minY = Math.min(minYtemp1, minYtemp2);

        //work out max
        maxYtemp1 = Math.max(aY, bY);
        maxYtemp2 = Math.max(cY,dY);

        maxY = Math.max(maxYtemp1, maxYtemp2);

        /*
         * work out the X coord where the 2 lines intersect
         * then check if that x is within the bounding box of the 4 coords*/
        double numerator = ((aX - bX)*cX*dY + aY*bX*(cX - dX)) - ((aX - bX)*cY*dX  + aX*bY*(cX - dX));
        double denominator = (aY-bY)*(cX-dX) - (aX-bX)*(cY-dY);

        double gradient = (aY - bY) / (aX - bX);

        double intersectingX = numerator/denominator;
        double intersectingY = gradient*(intersectingX - aX) + aY;

        return onSegment(aX, aY, bX, bY,intersectingX, intersectingY) && onSegment(cX, cY, dX, dY,intersectingX, intersectingY);

    }

    // Check if line segments (A-B) and (C-D) intersect
    public boolean isGoingToIntersect(int nodeA, int nodeB, int nodeC, int nodeD) {
        double aX = mapOfCoords[nodeA].getX();
        double aY = mapOfCoords[nodeA].getY();
        double bX = mapOfCoords[nodeB].getX();
        double bY = mapOfCoords[nodeB].getY();
        double cX = mapOfCoords[nodeC].getX();
        double cY = mapOfCoords[nodeC].getY();
        double dX = mapOfCoords[nodeD].getX();
        double dY = mapOfCoords[nodeD].getY();

        return doIntersect(aX, aY, bX, bY, cX, cY, dX, dY);
    }

    // Helper to check intersection
    private boolean doIntersect(double ax, double ay, double bx, double by,
                                double cx, double cy, double dx, double dy) {
        int o1 = orientation(ax, ay, bx, by, cx, cy);
        int o2 = orientation(ax, ay, bx, by, dx, dy);
        int o3 = orientation(cx, cy, dx, dy, ax, ay);
        int o4 = orientation(cx, cy, dx, dy, bx, by);

        // General case
        if (o1 != o2 && o3 != o4) return true;

        // Special Cases - colinear and on segment
        if (o1 == 0 && onSegment(ax, ay, cx, cy, bx, by)) return true;
        if (o2 == 0 && onSegment(ax, ay, dx, dy, bx, by)) return true;
        if (o3 == 0 && onSegment(cx, cy, ax, ay, dx, dy)) return true;
        if (o4 == 0 && onSegment(cx, cy, bx, by, dx, dy)) return true;

        return false;
    }

    // Orientation helper
    private int orientation(double x1, double y1, double x2, double y2, double x3, double y3) {
        double val = (y2 - y1) * (x3 - x2) - (x2 - x1) * (y3 - y2);
        if (Math.abs(val) < 1e-10) return 0; // colinear
        return (val > 0) ? 1 : 2; // clock or counterclockwise
    }

    // On-segment helper
    private boolean onSegment(double x1, double y1, double x2, double y2, double x3, double y3) {
        return x2 <= Math.max(x1, x3) && x2 >= Math.min(x1, x3) &&
                y2 <= Math.max(y1, y3) && y2 >= Math.min(y1, y3);
    }


    public Node[] getMapOfCoords(){
        return mapOfCoords;
    }

    public  void draw(){
        Frame newFrame = new Frame();
        newFrame.drawFrame(mapOfCoords, adjacencyMatrix);
    }

}
