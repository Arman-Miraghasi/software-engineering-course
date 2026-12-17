package org.example;

final class PublishedState implements DocumentState {
    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.PUBLISHED;
    }

    @Override
    public void unpublish(Document document) {
        document.setState(new DraftState());
    }

    @Override
    public void archive(Document document) {
        document.setState(new ArchivedState());
    }
}
