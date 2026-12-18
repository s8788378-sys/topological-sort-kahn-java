package topologicalsortkahn;
import java.util.*;
public class TopologicalSortKahn {
public static List<Integer>topologicalSort(int vertices, List<List<Integer>> adj){
    int[] inDegree = new int[vertices];
    for (int u = 0; u < vertices; u++) {
        for (int v : adj.get(u)) {
            inDegree[v]++;
        }
    }

    Queue queue = new Queue();
    for (int i = 0; i < vertices; i++) {
        if (inDegree[i] == 0) {
            queue.offer(i);
        }
    }

    List<Integer> result = new ArrayList<>();


    while (!queue.isEmpty()) {
        int u = queue.poll();
        result.add(u);

        for (int v : adj.get(u)) {
            inDegree[v]--;
            if (inDegree[v] == 0) {
                queue.offer(v);
            }
        }
    }

    if (result.size() != vertices) {
        System.out.println("تنبيه: المخطط يحتوي على دورة (Cycle)! لا يوجد ترتيب طوبولوجي.");
        return new ArrayList<>();
    }

    return result;
}

  public static void main(String[] args) {
    int vertices = 5;
    List<List<Integer>> adj = new ArrayList<>();
    for (int i = 0; i < vertices; i++) adj.add(new ArrayList<>());

    adj.get(0).add(2);
adj.get(1).add(2);
adj.get(1).add(3);
 adj.get(2).add(4); 
adj.get(3).add(4);

    List<Integer> order = topologicalSort(vertices, adj);
    if (!order.isEmpty()) {
        System.out.println("Topological Sort(Kahn): " + order);
}
    }
}
class Queue {
    private LinkedList<Integer> list = new LinkedList<>();
    void offer(int x) {
        list.addLast(x); 
    }
    int poll() {
        return list.removeFirst();
    }
    boolean isEmpty() { 
        return list.isEmpty();
    }
}

    
