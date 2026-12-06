/** Demo driver: builds a sample tree and shows size calculation, search and delete. */
public class Main {
    public static void main(String[] args) {
        Folder root = new Folder("root");
        Folder docs = new Folder("Documents");
        Folder pics = new Folder("Pictures");
        Folder work = new Folder("Work");

        docs.add(new FileItem("resume.pdf", 2048));
        docs.add(new FileItem("notes.txt", 512));
        work.add(new FileItem("report.docx", 4096));
        docs.add(work);
        pics.add(new FileItem("photo1.jpg", 150000));
        pics.add(new FileItem("photo2.jpg", 175000));

        root.add(docs);
        root.add(pics);
        root.add(new FileItem("readme.md", 300));

        System.out.println("=== Directory Tree ===");
        root.display("");

        System.out.println("\nTotal size of root: " + root.getSize() + " B");
        System.out.println("Size of Documents: " + docs.getSize() + " B");

        System.out.println("\nSearching for 'report.docx': "
                + root.find("report.docx").map(FileSystemNode::getName).orElse("not found"));

        root.remove("readme.md");
        System.out.println("After deleting readme.md, root size: " + root.getSize() + " B");
    }
}
