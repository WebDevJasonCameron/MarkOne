package com.markone.presentation.renderers.block;

import com.markone.domain.interfaces.MarkdownStructure;
import com.markone.domain.markdown.models.Header;

import java.util.concurrent.atomic.AtomicReference;

public class HeadingRenderer {

    public String renderHeader(MarkdownStructure markdownStructure) {
        Header header = (Header) markdownStructure;
        return "Markdown Structure: HEADING \n" +
                "Level: " + header.getLevel() + "\n" +
                header.getContent();
    }
}
