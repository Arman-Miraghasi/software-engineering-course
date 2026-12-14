package org.example;

public interface DocumentVisitor {
    void visit(Heading heading);
    void visit(Paragraph paragraph);
    void visit(Image image);
    void visit(BulletList bulletList);
}
