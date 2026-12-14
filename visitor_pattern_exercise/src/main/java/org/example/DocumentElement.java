package org.example;

public interface DocumentElement {
    void accept(DocumentVisitor visitor);
}
