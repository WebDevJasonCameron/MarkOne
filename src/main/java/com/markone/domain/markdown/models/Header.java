package com.markone.domain.markdown.models;

import com.markone.domain.enums.MarkdownStructures;
import com.markone.domain.interfaces.MarkdownStructure;

public class Header implements MarkdownStructure {

    // ATT
    final private MarkdownStructures structure = MarkdownStructures.HEADING;
    private int level;
    private String content;

    // CONs

    // METHs
    public int determineLevel(String line) {
        int count = 0;
        while (count < line.length() && line.charAt(count) == '#') {
            count++;
        }
        return count;
    }

    // GETs & SETs
    public int getLevel() {
        return level;
    }
    public void setLevel(String line) {
        this.level =  determineLevel(line);
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    // OVRs
    @Override
    public MarkdownStructures getStructure() {
       return structure;
    }

    @Override
    public String toString() {
        return "Header{" +
                "structure=" + structure +
                ", level=" + level +
                ", content='" + content + '\'' +
                '}';
    }

}
