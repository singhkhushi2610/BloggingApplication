package com.blog.services.impl;

import com.blog.services.FileService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.mock.web.MockMultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

class FileServiceImplTest {

    private static final String TEST_DIR = "src/test/resources/uploads/";
    private static final String TEST_FILE_NAME = "test_image.png";

    @InjectMocks
    private FileServiceImpl fileService;

    @BeforeEach
    void setUp() throws IOException {
        MockitoAnnotations.openMocks(this);
        Files.createDirectories(Paths.get(TEST_DIR));
    }

    @Test
    void testUploadImage_Success() throws IOException {
        // Arrange
        MockMultipartFile mockFile = new MockMultipartFile(
                "file",
                TEST_FILE_NAME,
                "image/png",
                "dummy image content".getBytes()
        );

        // Act
        String uploadedFileName = fileService.uploadImage(TEST_DIR, mockFile);

        // Assert
        assertNotNull(uploadedFileName);
        assertTrue(Files.exists(Paths.get(TEST_DIR + uploadedFileName)));
    }

    @Test
    void testGetResource_Success() throws IOException {
        // Arrange
        String filePath = TEST_DIR + TEST_FILE_NAME;
        Files.write(Paths.get(filePath), "sample content".getBytes());

        // Act
        InputStream resourceStream = fileService.getResource(TEST_DIR, TEST_FILE_NAME);

        // Assert
        assertNotNull(resourceStream);
        assertEquals("sample content", new String(resourceStream.readAllBytes()));
    }

    @Test
    void testGetResource_FileNotFound() {
        // Act + Assert
        assertThrows(FileNotFoundException.class, () ->
                fileService.getResource(TEST_DIR, "non_existent.png")
        );
    }
}
