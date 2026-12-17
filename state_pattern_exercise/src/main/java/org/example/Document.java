package org.example;

public class Document {
    private final String title;
    private String content;
    private DocumentState state = new DraftState();

    public Document(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public DocumentStatus getStatus() {
        return state.getStatus();
    }

    public void edit(String content) {
        state.edit(this, content);
    }

    public void submit() {
        state.submit(this);
    }

    public void approve() {
        state.approve(this);
    }

    public void reject() {
        state.reject(this);
    }

    public void unpublish() {
        state.unpublish(this);
    }

    public void archive() {
        state.archive(this);
    }

    public void restore() {
        state.restore(this);
    }

    void setState(DocumentState state) {
        this.state = state;
    }

    void replaceContent(String content) {
        this.content = content;
    }
}
