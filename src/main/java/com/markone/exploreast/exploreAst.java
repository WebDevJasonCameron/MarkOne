package com.markone.exploreast;

import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;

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

        printOriginalMarkdown(document);
        System.out.println("\n");
        loopThroughChildrenGetType(document);
        System.out.println("\n");
        loopThroughChildrenPrintData(document);
        System.out.println("We just test outputs");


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

}
