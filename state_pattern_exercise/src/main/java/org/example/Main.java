package org.example;

public class Main {
    public static void main(String[] args) {
        Document doc = new Document("Design Patterns", "Version 1");
        System.out.println(doc.getStatus());
        doc.edit("Version 2");
        doc.submit();
        System.out.println(doc.getStatus());
        doc.reject();
        System.out.println(doc.getStatus());
        doc.edit("Version 3");
        doc.submit();
        doc.approve();
        System.out.println(doc.getStatus());
        try {
            doc.edit("Invalid version");
        } catch (IllegalStateException e) {
            System.out.println("Edit not allowed");
        }
        System.out.println(doc.getContent());
        doc.unpublish();
        System.out.println(doc.getStatus());
        doc.edit("Version 4");
        System.out.println(doc.getContent());
    }
}
