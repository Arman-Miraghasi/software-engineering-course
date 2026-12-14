package org.example;

public class DocumentStatisticsVisitor implements DocumentVisitor {
    private int headings;
    private int paragraphs;
    private int images;
    private int lists;
    private int listItems;

    @Override
    public void visit(Heading heading) {
        headings++;
    }

    @Override
    public void visit(Paragraph paragraph) {
        paragraphs++;
    }

    @Override
    public void visit(Image image) {
        images++;
    }

    @Override
    public void visit(BulletList bulletList) {
        lists++;
        listItems += bulletList.getItems().size();
    }

    public int getHeadings() {
        return headings;
    }

    public int getParagraphs() {
        return paragraphs;
    }

    public int getImages() {
        return images;
    }

    public int getLists() {
        return lists;
    }

    public int getListItems() {
        return listItems;
    }

    public int getTotalElements() {
        return headings + paragraphs + images + lists;
    }
}
