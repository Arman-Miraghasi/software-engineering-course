package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentExportTest {
    private static final String SAMPLE_HTML = """
            <h1>Design Patterns</h1>
            <p>Design patterns provide reusable solutions.</p>
            <h2>Available patterns</h2>
            <ul>
              <li>Observer</li>
              <li>Visitor</li>
              <li>Strategy</li>
            </ul>
            <img src="diagram.png" alt="Class diagram">\
            """;

    private static final String SAMPLE_MARKDOWN = """
            # Design Patterns

            Design patterns provide reusable solutions.

            ## Available patterns

            - Observer
            - Visitor
            - Strategy

            ![Class diagram](diagram.png)\
            """;

    @Test
    void exportsHeadingLevelsOneAndSix() {
        assertExports(documentWith(new Heading("Top level", 1)),
                "<h1>Top level</h1>", "# Top level");
        assertExports(documentWith(new Heading("Lowest level", 6)),
                "<h6>Lowest level</h6>", "###### Lowest level");
    }

    @Test
    void exportsParagraphExactly() {
        assertExports(documentWith(new Paragraph("A short paragraph.")),
                "<p>A short paragraph.</p>", "A short paragraph.");
    }

    @Test
    void omitsEmptyMarkdownParagraphsWithoutAddingSeparators() {
        Paragraph emptyParagraph = new Paragraph("");
        Document document = documentWith(
                emptyParagraph, new Paragraph("Before"), emptyParagraph,
                new Paragraph("After"), emptyParagraph);

        assertExports(documentWith(emptyParagraph), "<p></p>", "");
        assertExports(document,
                "<p></p>\n<p>Before</p>\n<p></p>\n<p>After</p>\n<p></p>",
                "Before\n\nAfter");
    }

    @Test
    void exportsImageWithUrlAndAltTextInTheRightPositions() {
        assertExports(documentWith(new Image("images/example.png", "Example image")),
                "<img src=\"images/example.png\" alt=\"Example image\">",
                "![Example image](images/example.png)");
    }

    @Test
    void exportsListItemsInOrder() {
        assertExports(documentWith(new BulletList(List.of("First", "Second", "Third"))),
                "<ul>\n  <li>First</li>\n  <li>Second</li>\n  <li>Third</li>\n</ul>",
                "- First\n- Second\n- Third");
    }

    @Test
    void exportsEmptyList() {
        assertExports(documentWith(new BulletList(List.of())), "<ul>\n</ul>", "");
    }

    @Test
    void omitsEmptyMarkdownListsWithoutAddingSeparators() {
        BulletList emptyList = new BulletList(List.of());
        Document document = documentWith(
                emptyList, new Paragraph("Before"), emptyList,
                new Paragraph("After"), emptyList);

        assertExports(document,
                "<ul>\n</ul>\n<p>Before</p>\n<ul>\n</ul>\n<p>After</p>\n<ul>\n</ul>",
                "Before\n\nAfter");
    }

    @Test
    void exportsTheCompleteExerciseExampleInOrder() {
        assertExports(sampleDocument(), SAMPLE_HTML, SAMPLE_MARKDOWN);
    }

    @Test
    void exportsEmptyDocumentAsAnEmptyString() {
        assertExports(new Document(), "", "");
    }

    @Test
    void repeatedExportsDoNotAccumulateContent() {
        Document document = sampleDocument();
        String firstHtml = HtmlExportVisitor.export(document);
        String secondHtml = HtmlExportVisitor.export(document);
        String firstMarkdown = MarkdownExportVisitor.export(document);
        String secondMarkdown = MarkdownExportVisitor.export(document);

        assertEquals(SAMPLE_HTML, firstHtml);
        assertEquals(firstHtml, secondHtml);
        assertEquals(SAMPLE_MARKDOWN, firstMarkdown);
        assertEquals(firstMarkdown, secondMarkdown);
    }

    @Test
    void htmlAndMarkdownExportsAreIndependent() {
        Document document = sampleDocument();

        assertEquals(SAMPLE_HTML, HtmlExportVisitor.export(document));
        assertEquals(SAMPLE_MARKDOWN, MarkdownExportVisitor.export(document));
        assertEquals(SAMPLE_HTML, HtmlExportVisitor.export(document));
    }

    private static void assertExports(Document document, String html, String markdown) {
        assertEquals(html, HtmlExportVisitor.export(document), "HTML");
        assertEquals(markdown, MarkdownExportVisitor.export(document), "Markdown");
    }

    private static Document sampleDocument() {
        return documentWith(
                new Heading("Design Patterns", 1),
                new Paragraph("Design patterns provide reusable solutions."),
                new Heading("Available patterns", 2),
                new BulletList(List.of("Observer", "Visitor", "Strategy")),
                new Image("diagram.png", "Class diagram"));
    }

    private static Document documentWith(DocumentElement... elements) {
        Document document = new Document();
        for (DocumentElement element : elements) {
            document.add(element);
        }
        return document;
    }
}
