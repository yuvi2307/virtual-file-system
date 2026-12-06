import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Composite node: a folder that can hold files and other folders. */
public class Folder implements FileSystemNode {
    private final String name;
    private final List<FileSystemNode> children = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemNode node) {
        if (node == this) {
            throw new IllegalArgumentException("Folder cannot contain itself");
        }
        children.add(node);
    }

    /** Removes a direct child by name. Returns true if something was removed. */
    public boolean remove(String childName) {
        return children.removeIf(n -> n.getName().equals(childName));
    }

    /** Recursively searches this folder and all sub-folders for a name. */
    public Optional<FileSystemNode> find(String target) {
        for (FileSystemNode node : children) {
            if (node.getName().equals(target)) {
                return Optional.of(node);
            }
            if (node instanceof Folder) {
                Optional<FileSystemNode> found = ((Folder) node).find(target);
                if (found.isPresent()) {
                    return found;
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public String getName() {
        return name;
    }

    /** Recursive size: sum of every child's size (files or folders). */
    @Override
    public long getSize() {
        long total = 0;
        for (FileSystemNode node : children) {
            total += node.getSize();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "+-- [" + name + "] (" + getSize() + " B)");
        for (FileSystemNode node : children) {
            node.display(indent + "    ");
        }
    }
}
