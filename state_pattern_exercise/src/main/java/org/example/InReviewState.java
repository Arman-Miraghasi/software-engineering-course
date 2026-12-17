package org.example;

final class InReviewState implements DocumentState {
    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.IN_REVIEW;
    }

    @Override
    public void approve(Document document) {
        document.setState(new PublishedState());
    }

    @Override
    public void reject(Document document) {
        document.setState(new DraftState());
    }
}
