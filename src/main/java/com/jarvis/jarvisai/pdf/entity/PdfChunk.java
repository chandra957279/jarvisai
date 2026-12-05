package com.jarvis.jarvisai.pdf.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pdf_chunks")
public class PdfChunk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "LONGTEXT", nullable = false)
    private String content;

    private int chunkIndex;

    public PdfChunk() {
    }

    public PdfChunk(String content, int chunkIndex) {
        this.content = content;
        this.chunkIndex = chunkIndex;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    public int getChunkIndex() {
        return chunkIndex;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setChunkIndex(int chunkIndex) {
        this.chunkIndex = chunkIndex;
    }
}