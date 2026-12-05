package com.jarvis.jarvisai.pdf.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jarvis.jarvisai.pdf.entity.PdfChunk;

public interface PdfChunkRepository extends JpaRepository<PdfChunk, Long> {

    @Query("""
            SELECT p
            FROM PdfChunk p
            WHERE LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
            ORDER BY p.chunkIndex ASC
            """)
    List<PdfChunk> searchByKeyword(
            @Param("keyword") String keyword);
}