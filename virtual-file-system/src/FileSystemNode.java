/**
 * Common interface for everything that can live in the virtual file system
 * (Composite pattern: files and folders are treated uniformly).
 */
public interface FileSystemNode {
    String getName();

    /** Size in bytes. A file returns its own size; a folder sums its children recursively. */
    long getSize();

    /** Prints this node (and, for folders, its whole subtree) with indentation. */
    void display(String indent);
}
