import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class EdgeAdder {
    private int[][] adjacencyMatrix;
    private Node[] mapOfCoords;
    //N represents the closest N nodes that are checked, bigger is slower but gives a
    // greater chance of finding a potential edge to make
    private int N;
    
    public EdgeAdder(int[][] adjacencyMatrix, Node[] mapOfCoords){
        this.adjacencyMatrix = adjacencyMatrix;
        this.mapOfCoords = mapOfCoords;
        N = 4;
    }

    public Node[] getMapOfCoords(){
        return mapOfCoords;
    }

    public void addEdge(int indexA, int indexB){
        adjacencyMatrix[indexA][indexB] = 1;
        adjacencyMatrix[indexB][indexA] = 1;
    }

    //edge from node1 to node2
    public boolean isEdgeValid(int indexOfNode1, int indexOfNode2){
        IntersectionLogic il = new IntersectionLogic(mapOfCoords);
        boolean edgeIntersects = false;

        for (int i =0; i < adjacencyMatrix.length; i++){
            for (int j=i+1; j < adjacencyMatrix.length; j++){
                //checks through every current edge, see if they intersect
                if (adjacencyMatrix[i][j] == 1){
                    if (il.isGoingToIntersect(indexOfNode1, indexOfNode2, i, j)){
                        edgeIntersects = true;
                    }
                }
            }
        }

        if (!edgeIntersects){
            //addEdge(indexOfNode1, indexOfNode2);
            //addEdge(indexOfNode1, indexOfNode2);
            //System.out.println("EDGE wont intersect "+mapOfCoords[indexOfNode1]+" to "+mapOfCoords[indexOfNode2]);
            //System.out.println(" and");
            //System.out.println(indexOfNode1+", "+ indexOfNode2);
        }

        //if edge is valid, return true
        return !edgeIntersects;
    }

    //gets the number of edges a Node has
    public int getNumberOfEdges(int indexOfNode){
        int count = 0;

        for (int i=0; i < adjacencyMatrix[indexOfNode].length; i++){
            if (adjacencyMatrix[indexOfNode][i] == 1){
                count++;
            }
        }

        return count;
    }



    public void displayEdges(){
        int lineCount= 0;
        for (int i = 0; i < adjacencyMatrix.length; i++){
            for (int j = i+1; j < adjacencyMatrix.length; j++){
                System.out.print(adjacencyMatrix[i][j]+" ");
                if (adjacencyMatrix[i][j] == 1){
                    lineCount++;
                }
            }
            System.out.println();
        }

        System.out.println(lineCount+" lines added after");
    }

    public int[][] getAdjacencyMatrix(){
        return adjacencyMatrix;
    }
    
}
