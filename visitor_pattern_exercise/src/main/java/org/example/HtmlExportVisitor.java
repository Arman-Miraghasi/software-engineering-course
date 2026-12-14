package org.example;

import java.util.StringJoiner;

public class HtmlExportVisitor implements DocumentVisitor {
    private final StringJoiner blocks = new StringJoiner("\n");

    private HtmlExportVisitor() {
    }

    public static String export(Document document) {
        HtmlExportVisitor visitor = new HtmlExportVisitor();
        document.accept(visitor);
        return visitor.blocks.toString();
    }

    @Override
    public void visit(Heading heading) {
        String tag = "h" + heading.getLevel();
        blocks.add("<" + tag + ">" + heading.getText() + "</" + tag + ">");
    }

    @Override
    public void visit(Paragraph paragraph) {
        blocks.add("<p>" + paragraph.getText() + "</p>");
    }

    @Override
    public void visit(Image image) {
        blocks.add("<img src=\"" + image.getUrl() + "\" alt=\"" + image.getAltText() + "\">");
    }

    @Override
    public void visit(BulletList bulletList) {
        StringJoiner lines = new StringJoiner("\n");
        lines.add("<ul>");
        for (String item : bulletList.getItems()) {
            lines.add("  <li>" + item + "</li>");
        }
        lines.add("</ul>");
        blocks.add(lines.toString());
    }
}
