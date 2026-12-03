/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null) return null;
        Set<Node> clonedNodes=new HashSet<>();
        Map<Integer,Node> mapping=new HashMap<>();
        clone(node,mapping,clonedNodes);
        return mapping.get(node.val);
        
    }

    private void clone(Node node,Map<Integer,Node> mapping,Set<Node> clonedNodes){
        Node newNode=new Node(node.val);
        mapping.put(node.val,newNode);
        clonedNodes.add(node);
        for(Node neb:node.neighbors){
            if(!clonedNodes.contains(neb)){
                clone(neb,mapping,clonedNodes);
            }
            newNode.neighbors.add(mapping.get(neb.val));
        }
    }
}