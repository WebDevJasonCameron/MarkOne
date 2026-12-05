package com.markone.exploreast;

import com.vladsch.flexmark.parser.Parser;
import com.vladsch.flexmark.util.ast.Node;

public class exploreAst {

    public static void main(String[] args) {
        Parser parser = Parser.builder().build();
        Node document = parser.parse("# Lothar");
        System.out.println(document);
        System.out.println(document.getFirstChild());
        System.out.println(document.getClass().getSimpleName());
        System.out.println(document.getFirstChild().getClass().getSimpleName());
    }
}
