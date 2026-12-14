package org.example;

import java.util.StringJoiner;

public class MarkdownExportVisitor implements DocumentVisitor {
    private final StringJoiner blocks = new StringJoiner("\n\n");

    private MarkdownExportVisitor() {
    }

    public static String export(Document document) {
        MarkdownExportVisitor visitor = new MarkdownExportVisitor();
        document.accept(visitor);
        return visitor.blocks.toString();
    }

    @Override
    public void visit(Heading heading) {
        blocks.add("#".repeat(heading.getLevel()) + " " + heading.getText());
    }

    @Override
    public void visit(Paragraph paragraph) {
        String text = paragraph.getText();
        if (!text.isEmpty()) {
            blocks.add(text);
        }
    }

    @Override
    public void visit(Image image) {
        blocks.add("![" + image.getAltText() + "](" + image.getUrl() + ")");
    }

    @Override
    public void visit(BulletList bulletList) {
        if (bulletList.getItems().isEmpty()) {
            return;
        }

        StringJoiner lines = new StringJoiner("\n");
        for (String item : bulletList.getItems()) {
            lines.add("- " + item);
        }
        blocks.add(lines.toString());
    }
}
