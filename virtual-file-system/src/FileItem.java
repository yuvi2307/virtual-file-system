/** Leaf node: a single file with a name and a size in bytes. */
public class FileItem implements FileSystemNode {
    private final String name;
    private final long size;

    public FileItem(String name, long size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size cannot be negative");
        }
        this.name = name;
        this.size = size;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public long getSize() {
        return size;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "|-- " + name + " (" + size + " B)");
    }
}
