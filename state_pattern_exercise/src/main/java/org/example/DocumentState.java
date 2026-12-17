package org.example;

interface DocumentState {
    DocumentStatus getStatus();

    default void edit(Document document, String content) {
        throw notAllowed("edit");
    }

    default void submit(Document document) {
        throw notAllowed("submit");
    }

    default void approve(Document document) {
        throw notAllowed("approve");
    }

    default void reject(Document document) {
        throw notAllowed("reject");
    }

    default void unpublish(Document document) {
        throw notAllowed("unpublish");
    }

    default void archive(Document document) {
        throw notAllowed("archive");
    }

    default void restore(Document document) {
        throw notAllowed("restore");
    }

    private IllegalStateException notAllowed(String operation) {
        return new IllegalStateException("Cannot " + operation + " a document in " + getStatus());
    }
}
