public class Node {
    int col, row;
    int gCost, hCost, fCost;

    Node parent; // De onde viemos

    boolean start, goal, solid, open, checked, path;

    public Node(int col, int row){
        this.col = col;
        this.row = row;
    }

    public void calcCosts(Node goalNode){
        int xDistance = Math.abs(col - goalNode.col);
        int yDistance = Math.abs(row - goalNode.col );
        fCost = gCost + hCost;
    }


}
