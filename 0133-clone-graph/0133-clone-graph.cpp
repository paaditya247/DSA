class Solution {
public:
    unordered_map<Node*, Node*> mp;

    Node* cloneGraph(Node* node) {

        if (node == NULL)
            return NULL;

        // If already cloned, return its copy
        if (mp.count(node))
            return mp[node];

        // Create a new node
        Node* clone = new Node(node->val);

        // Store mapping before visiting neighbors
        mp[node] = clone;

        // Clone all neighbors
        for (Node* neighbor : node->neighbors) {
            clone->neighbors.push_back(cloneGraph(neighbor));
        }

        return clone;
    }
};