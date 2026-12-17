package org.example;

final class ArchivedState implements DocumentState {
    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.ARCHIVED;
    }

    @Override
    public void restore(Document document) {
        document.setState(new PublishedState());
    }
}
