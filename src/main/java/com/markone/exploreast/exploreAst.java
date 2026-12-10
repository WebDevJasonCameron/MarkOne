package com.markone.exploreast;

import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;
import com.vladsch.flexmark.ast.Heading;

public class exploreAst {

    public static void main(String[] args) {

        String markdown = """
                # Lothar
                
                Lothar is a mighty barbarian.
                
                ## Equipment
                
                - Great Axe
                - Shield
                """;

        Parser parser = Parser.builder().build();
        Node document = parser.parse(markdown);

//        printOriginalMarkdown(document);
//        quickBarPrint();
//        loopThroughChildrenGetType(document);
//        quickBarPrint();
//        loopThroughChildrenPrintData(document);
//        quickBarPrint();
//        inspectHeadings(document);
        quickBarPrint();
        inspectTree(document, 0);


    }

    public static void quickBarPrint(){
        System.out.println("------------------");
    }

    public static void printOriginalMarkdown(Node document) {
        System.out.println(document.getChars());
    }

    public static void loopThroughChildrenGetType(Node document) {
        for (Node child : document.getChildren()) {
            System.out.println(child.getClass().getSimpleName());
        }
    }

    public static void loopThroughChildrenPrintData(Node document) {
        for (Node child : document.getChildren()) {
            System.out.println(child.getChars());
        }
    }

    public static void inspectHeadings(Node document) {
        for (Node child : document.getChildren()) {
            if (child instanceof Heading heading) {
                System.out.println("Structure: Heading" );
                System.out.println("Level: " + heading.getLevel());
                System.out.println("Content: " + heading.getText());

            }
        }
    }

    public static void inspectTree(Node node, int depth) {
        System.out.println(" ".repeat(depth) + node.getClass().getSimpleName());

        for (Node child : node.getChildren()) {
            inspectTree(child, depth + 1);
        }
    }

}
