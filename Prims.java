import java.util.ArrayList;
import java.util.Arrays;

public class Prims {
    private Node[] mapOfCoords;
    private ArrayList<Node> partOfMST;
    private ArrayList<Node> notPartOfMST;
    private  int[][] adjacencyMatrix;

    public Prims(){
        partOfMST = new ArrayList<>();
        notPartOfMST = new ArrayList<>();
    }

    //generates initial random points
    public Node[] generateRandomPoints(int numberOfPoints, int maxX, int maxY){
        mapOfCoords = new Node[numberOfPoints];

        adjacencyMatrix = new int[numberOfPoints][numberOfPoints];

        //generates a random point, adds it to map
        for (int i =0; i<numberOfPoints; i++){
            int coordX = (int)(Math.random()*maxX);
            int coordY = (int)(Math.random()*maxY);

            Node newNode = new Node(new double[]{coordX, coordY});

            mapOfCoords[i] = newNode;
        }

        return mapOfCoords;
    }

    public Node[] getMapOfCoords(){
        return mapOfCoords;
    }

    //starts off the adjacency matrix
    public  void findClosestNodes(){
        //from all of MST, look for closest node to any point of the MST

        //find the initial node connection to make, the 2 closest points
        double shortestDistance = 10000;
        int[] currentClosestNodes = new int[2];

        for (int i =0; i < mapOfCoords.length-1; i++){
            for (int j = 0; j < mapOfCoords.length-1; j++){
                double distance = mapOfCoords[i].distanceTo(mapOfCoords[j]);

                if (distance <= shortestDistance && distance > 0){
                    shortestDistance = distance;
                    currentClosestNodes = new int[]{i, j};
                }
            }
        }

        //hardcoding the closest 2 points into the adjacency matrix for a starting point
        adjacencyMatrix[currentClosestNodes[0]][currentClosestNodes[1]] = 1;
        adjacencyMatrix[currentClosestNodes[1]][currentClosestNodes[0]] = 1;

        //add starting 2 points to partOfMST
        partOfMST.add(mapOfCoords[currentClosestNodes[0]]);
        partOfMST.add(mapOfCoords[currentClosestNodes[1]]);


        //creates the rest of the map which isn't part of the MST yet
        notPartOfMST.addAll(Arrays.asList(mapOfCoords));

        //remove starting 2 points from notPartOfMST
        notPartOfMST.remove(mapOfCoords[currentClosestNodes[0]]);
        notPartOfMST.remove(mapOfCoords[currentClosestNodes[1]]);
    }

    //iterates through every part of MST, checks distance to every node not in MST
    public void findClosestNodeToMST(){
        double shortestDistance = 10000;
        int closestNodeToMST = 0;
        int closestPartOfMSTtoNode = 0;

        //iterates through nodes of MST
        for (int i = 0; i < partOfMST.size(); i++){
            //iterates through nodes not in MST
            for (int j = 0; j < notPartOfMST.size(); j++){
                if (partOfMST.get(i).distanceTo(notPartOfMST.get(j)) < shortestDistance && partOfMST.get(i).distanceTo(notPartOfMST.get(j)) > 0 ){
                    shortestDistance = partOfMST.get(i).distanceTo(notPartOfMST.get(j));

                    closestPartOfMSTtoNode = i;
                    closestNodeToMST = j;
                }
            }
        }

        //THEN ADD THIS EDGE TO THE ADJACENCY MATRIX
        //row of adjmatrix = the closest part of mst to node, referenced from nodemap LINEAR SEARCH

        int indexOfClosestPartOfMSTToNodeInAllCoords = -1;
        for (int i = 0; i < mapOfCoords.length; i++){
            if (mapOfCoords[i].equals(partOfMST.get(closestPartOfMSTtoNode))){
                //System.out.println(mapOfCoords[i]+" = "+partOfMST.get(closestPartOfMSTtoNode)+ " index = "+i);
                indexOfClosestPartOfMSTToNodeInAllCoords = i;
            }
        }

        int indexOfClosestNodeToMSTInAllCoords = -1;
        for (int i = 0; i < mapOfCoords.length; i++){
            if (mapOfCoords[i].equals(notPartOfMST.get(closestNodeToMST))){
                indexOfClosestNodeToMSTInAllCoords = i;
            }
        }

        adjacencyMatrix[indexOfClosestPartOfMSTToNodeInAllCoords][indexOfClosestNodeToMSTInAllCoords] = 1;
        adjacencyMatrix[indexOfClosestNodeToMSTInAllCoords][indexOfClosestPartOfMSTToNodeInAllCoords] = 1;

        //adds the node that is closest to the MST but not in it
        partOfMST.add(notPartOfMST.get(closestNodeToMST));
        //the node moves from notInMST to MST
        notPartOfMST.remove(closestNodeToMST);

    }

    public  void draw(){
        Frame newFrame = new Frame();
        newFrame.drawFrame(mapOfCoords, adjacencyMatrix);
    }

    public ArrayList<Node> getNotInMST(){
        return notPartOfMST;
    }

    public ArrayList<Node> getPartOfMST() {
        return partOfMST;
    }

    public int[][] getAdjacencyMatrix(){return adjacencyMatrix;}

}
