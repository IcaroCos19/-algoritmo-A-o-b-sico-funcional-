import javax.swing.JPanel;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GridPanel extends JPanel {
    //Configuracao da tela e do Grid
    final int maxCol = 15;
    final int maxRow = 10;
    final int nodeSize = 50;

    Node[][] node = new Node[maxCol][maxRow];
    Node startNode, goalNode, currentNode;

    //Lista de Algoritmo
    ArrayList<Node> openList = new ArrayList<>();
    ArrayList<Node> checkedList = new ArrayList<>();
    boolean goalReached = false;

    public GridPanel(){
        this.setPreferredSize(new Dimension(maxCol * nodeSize, maxRow * nodeSize));
        this.setBackground(Color.BLACK);


        //inicializando o grid
        for(int col = 0; col < maxCol; col++){
            for(int row = 0; row < maxRow; row++){
                node[col][row] = new Node(col, row);
            }
        }

        //Definindo o inicio
        setStartNode(2, 5);
        setGoalNode(12, 5);

        // Colocando alguns obstáculos
        setSolidNode(7, 4);
        setSolidNode(7, 5);
        setSolidNode(7, 6);
        setSolidNode(7, 9);
        setSolidNode(9, 6);
    }

    private void setStartNode(int col, int row){
        node[col][row].start = true;
        startNode = node[col][row];
        currentNode = startNode;
    }

    private void setGoalNode(int col, int row){
        node[col][row].goal = true;
        goalNode = node[col][row];
    }

    private void setSolidNode(int col, int row){
        node[col][row].solid = true;
    }

    //Metodo do Swing para pintar e tela
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        for(int col = 0; col < maxCol; col ++){
            for(int row = 0; row < maxRow; row ++){
                // Pintando de acordo com o estado do nó
                if(node[col][row].start) g.setColor(Color.BLUE);
                else if(node[col][row].goal) g.setColor(Color.RED);
                else if(node[col][row].solid) g.setColor(Color.DARK_GRAY);
                else if(node[col][row].path) g.setColor(Color.GREEN);
                else if(node[col][row].open) g.setColor(Color.CYAN);
                else if(node[col][row].checked) g.setColor(Color.ORANGE);
                else g.setColor(Color.WHITE);

                // Desenha o quadrado e a borda
                g.fillRect(col * nodeSize, row * nodeSize, nodeSize, nodeSize);
                g.setColor(Color.BLACK);
                g.drawRect(col * nodeSize, row * nodeSize, nodeSize, nodeSize);
            }
        }

    }

    public void autoSearch() {

        while(!goalReached && openList.size() > 0 || currentNode == startNode){
            searchStep();
        }
        repaint();

    }
    public void startSearchAnimation() {
        // Intervalo entre cada passo em milissegundos (ex: 50ms)
        // Aumente esse valor para deixar a animação mais lenta
        int delay = 50;

        Timer timer = new Timer(delay, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Avalia exatamente a mesma condição que tínhamos no while
                if (!goalReached && (openList.size() > 0 || currentNode == startNode)) {

                    searchStep();
                    repaint(); // Força a tela a desenhar os novos nós abertos/fechados

                } else {
                    // Quando achar o alvo (ou se não houver caminho possível), para o timer
                    ((Timer) e.getSource()).stop();
                }
            }
        });

        timer.start();
    }

    private void searchStep(){
        currentNode.checked = true;
        openList.remove(currentNode);

        // Verifica vizinhos: Cima, Baixo, Esquerda, Direita
        openNode(currentNode.col, currentNode.row - 1);
        openNode(currentNode.col, currentNode.row + 1);
        openNode(currentNode.col - 1, currentNode.row);
        openNode(currentNode.col + 1, currentNode.row);

        //Acha o melhor
        int bestNodeIndex = 0;
        int bestNodeFCost = 999;

        for(int i = 0; i < openList.size(); i++) {
            if(openList.get(i).fCost < bestNodeFCost) {
                bestNodeIndex = i;
                bestNodeFCost = openList.get(i).fCost;
            } else if(openList.get(i).fCost == bestNodeFCost) {
                if(openList.get(i).hCost < openList.get(bestNodeIndex).hCost) {
                    bestNodeIndex = i;
                }
            }
        }

        if(openList.size() > 0){
            currentNode = openList.get(bestNodeIndex);
        }

        if(currentNode == goalNode){
            goalReached = true;
            trackPath();
        }

    }

    private void openNode(int col, int row){
        if(col >= 0 && col < maxCol && row >=0 && row < maxRow
        && !node[col][row].solid && !node[col][row].checked && !node[col][row].open){
            node [col][row].open = true;
            node[col][row].parent = currentNode;

            //calcula o G e o H do no
            node[col][row].gCost = currentNode.gCost + 1;
            node[col][row].calcCosts(goalNode);

            openList.add(node[col][row]);
        }
    }

    private void trackPath(){
        Node current = goalNode;
        while(current != startNode){
            current = current.parent;
            if(current != startNode){
                current.path = true;
            }
        }
    }

}
