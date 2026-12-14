package org.example;

import java.util.List;

public class BulletList implements DocumentElement {
    private final List<String> items;

    public BulletList(List<String> items) {
        this.items = List.copyOf(items);
    }

    public List<String> getItems() {
        return items;
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }
}
