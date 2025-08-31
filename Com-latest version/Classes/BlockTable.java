package Classes;

import java.util.*;

public class BlockTable {
    public static class NodeInfo {
        public final int line;
        public final String type;
        public final ASTNode node;

        public NodeInfo(int line, String type, ASTNode node) {
            this.line = line;
            this.type = type;
            this.node = node;
        }
    }

    public static class Block {
        public final int blockId;
        public final int startLine;
        public int endLine;
        public final List<NodeInfo> nodes = new ArrayList<>();
        public String getNodePosition(int line) {

            nodes.sort(Comparator.comparingInt(n -> n.line));

            List<NodeInfo> directives = new ArrayList<>();
            for (NodeInfo n : nodes) {
                if ("ngfor".equalsIgnoreCase(n.type) || "ngif".equalsIgnoreCase(n.type)) {
                    directives.add(n);
                }
            }

            if (directives.isEmpty()) return "none";

            for (int i = 0; i < directives.size(); i++) {
                if (directives.get(i).line == line) {
                    if (directives.size() == 1) return "only";
                    if (i == 0) return "first";
                    if (i == directives.size() - 1) return "last";
                    return "middle";
                }
            }
            return "not-found";
        }

        public List<NodeInfo> getNodes() {
            return nodes;
        }

        public Block(int blockId, int startLine) {
            this.blockId = blockId;
            this.startLine = startLine;
        }


        public List<ASTNode> getOrderedDirectiveNodes() {
            List<NodeInfo> directives = new ArrayList<>();
            for (NodeInfo n : nodes) {
                if ("ngfor".equalsIgnoreCase(n.type) || "ngif".equalsIgnoreCase(n.type)) {
                    directives.add(n);
                }
            }
            directives.sort(Comparator.comparingInt(a -> a.line));
            List<ASTNode> orderedNodes = new ArrayList<>();
            for (NodeInfo n : directives) orderedNodes.add(n.node);
            return orderedNodes;
        }
    }

    private final Map<Integer, Block> blocks = new HashMap<>();
    private int currentBlockId = 0;


    public int startBlock(int line) {
        currentBlockId++;
        Block b = new Block(currentBlockId, line);
        blocks.put(currentBlockId, b);
        return currentBlockId;
    }

    public void endBlock(int blockId, int line) {
        Block b = blocks.get(blockId);
        if (b != null) {
            b.endLine = line;
        }
    }


    public void addNode(int blockId, ASTNode node, String type, int line) {
        Block b = blocks.get(blockId);
        if (b != null) {
            b.nodes.add(new NodeInfo(line, type, node));
        }
    }


    public Block getBlockForLine(int line) {
        for (Block b : blocks.values()) {
            if (line > b.startLine && (b.endLine == 0 || line < b.endLine)) {
                return b;
            }
        }
        return null;
    }

    public Block getBlock(int blockId) {
        return blocks.get(blockId);
    }


    public static Block lookupBlock(Map<Integer, Block> map, int blockId) {
        return map.get(blockId);
    }


    public void printBlocks() {
        for (Block b : blocks.values()) {
            System.out.println("Block " + b.blockId + " (" + b.startLine + "-" + b.endLine + ")");
            for (NodeInfo n : b.nodes) {
                System.out.println("  " + n.type + " at line " + n.line);
            }
        }
    }
}
