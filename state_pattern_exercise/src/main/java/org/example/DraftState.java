package org.example;

final class DraftState implements DocumentState {
    @Override
    public DocumentStatus getStatus() {
        return DocumentStatus.DRAFT;
    }

    @Override
    public void edit(Document document, String content) {
        document.replaceContent(content);
    }

    @Override
    public void submit(Document document) {
        document.setState(new InReviewState());
    }
}
