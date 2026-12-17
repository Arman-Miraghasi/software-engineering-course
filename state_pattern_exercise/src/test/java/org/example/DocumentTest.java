package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.util.function.Consumer;

import static org.example.DocumentStatus.ARCHIVED;
import static org.example.DocumentStatus.DRAFT;
import static org.example.DocumentStatus.IN_REVIEW;
import static org.example.DocumentStatus.PUBLISHED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DocumentTest {
    private static final String TITLE = "Title";
    private static final String ORIGINAL = "Original";

    @Test
    void newDocumentStartsInDraft() {
        assertDocument(draftDocument(), DRAFT, TITLE, ORIGINAL);
    }

    @Test
    void editReplacesContentAndKeepsDocumentInDraft() {
        Document document = draftDocument();
        document.edit("Replacement");
        assertDocument(document, DRAFT, TITLE, "Replacement");
    }

    @Test
    void submitMovesDraftToInReview() {
        Document document = draftDocument();
        document.submit();
        assertDocument(document, IN_REVIEW, TITLE, ORIGINAL);
    }

    @Test
    void approveMovesInReviewToPublished() {
        Document document = documentInReview();
        document.approve();
        assertDocument(document, PUBLISHED, TITLE, ORIGINAL);
    }

    @Test
    void rejectMovesInReviewToDraft() {
        Document document = documentInReview();
        document.reject();
        assertDocument(document, DRAFT, TITLE, ORIGINAL);
    }

    @Test
    void unpublishMovesPublishedToDraft() {
        Document document = publishedDocument();
        document.unpublish();
        assertDocument(document, DRAFT, TITLE, ORIGINAL);
    }

    @Test
    void archiveMovesPublishedToArchived() {
        Document document = publishedDocument();
        document.archive();
        assertDocument(document, ARCHIVED, TITLE, ORIGINAL);
    }

    @Test
    void restoreMovesArchivedToPublished() {
        Document document = archivedDocument();
        document.restore();
        assertDocument(document, PUBLISHED, TITLE, ORIGINAL);
    }

    @ParameterizedTest
    @EnumSource(value = Operation.class, names = {"APPROVE", "REJECT", "UNPUBLISH", "ARCHIVE", "RESTORE"})
    void draftRejectsForbiddenOperations(Operation operation) {
        assertForbidden(draftDocument(), DRAFT, operation);
    }

    @ParameterizedTest
    @EnumSource(value = Operation.class, names = {"EDIT", "SUBMIT", "UNPUBLISH", "ARCHIVE", "RESTORE"})
    void inReviewRejectsForbiddenOperations(Operation operation) {
        assertForbidden(documentInReview(), IN_REVIEW, operation);
    }

    @ParameterizedTest
    @EnumSource(value = Operation.class, names = {"EDIT", "SUBMIT", "APPROVE", "REJECT", "RESTORE"})
    void publishedRejectsForbiddenOperations(Operation operation) {
        assertForbidden(publishedDocument(), PUBLISHED, operation);
    }

    @ParameterizedTest
    @EnumSource(value = Operation.class, names = {"EDIT", "SUBMIT", "APPROVE", "REJECT", "UNPUBLISH", "ARCHIVE"})
    void archivedRejectsForbiddenOperations(Operation operation) {
        assertForbidden(archivedDocument(), ARCHIVED, operation);
    }

    @Test
    void publishingCycleAllowsRevisionAndResubmissionAfterRejection() {
        Document document = draftDocument();
        document.edit("First revision");
        document.submit();
        assertDocument(document, IN_REVIEW, TITLE, "First revision");
        document.reject();
        assertDocument(document, DRAFT, TITLE, "First revision");

        document.edit("Second revision");
        document.submit();
        assertDocument(document, IN_REVIEW, TITLE, "Second revision");
        document.approve();
        assertDocument(document, PUBLISHED, TITLE, "Second revision");

        document.unpublish();
        assertDocument(document, DRAFT, TITLE, "Second revision");
        document.edit("Third revision");
        assertDocument(document, DRAFT, TITLE, "Third revision");
    }

    @Test
    void documentsHaveIndependentLifecycles() {
        Document first = publishedDocument();
        Document second = new Document("Other title", "Other content");

        second.edit("Other revision");
        second.submit();
        assertDocument(first, PUBLISHED, TITLE, ORIGINAL);
        assertDocument(second, IN_REVIEW, "Other title", "Other revision");

        first.unpublish();
        first.edit("First revision");
        assertDocument(first, DRAFT, TITLE, "First revision");
        assertDocument(second, IN_REVIEW, "Other title", "Other revision");
    }

    private static Document draftDocument() {
        return new Document(TITLE, ORIGINAL);
    }

    private static Document documentInReview() {
        Document document = draftDocument();
        document.submit();
        return document;
    }

    private static Document publishedDocument() {
        Document document = documentInReview();
        document.approve();
        return document;
    }

    private static Document archivedDocument() {
        Document document = publishedDocument();
        document.archive();
        return document;
    }

    private static void assertForbidden(Document document, DocumentStatus status, Operation operation) {
        assertDocument(document, status, TITLE, ORIGINAL);
        assertThrows(IllegalStateException.class, () -> operation.action.accept(document));
        assertDocument(document, status, TITLE, ORIGINAL);
    }

    private static void assertDocument(Document document, DocumentStatus status, String title, String content) {
        assertEquals(status, document.getStatus());
        assertEquals(title, document.getTitle());
        assertEquals(content, document.getContent());
    }

    private enum Operation {
        EDIT(document -> document.edit("Forbidden edit")),
        SUBMIT(Document::submit),
        APPROVE(Document::approve),
        REJECT(Document::reject),
        UNPUBLISH(Document::unpublish),
        ARCHIVE(Document::archive),
        RESTORE(Document::restore);

        private final Consumer<Document> action;

        Operation(Consumer<Document> action) {
            this.action = action;
        }
    }
}
