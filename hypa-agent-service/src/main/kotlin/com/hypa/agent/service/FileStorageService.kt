package com.hypa.agent.service

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption
import java.util.UUID

@Service
class FileStorageService(

    @Value("\${file.upload-dir:uploads}")
    private val uploadDir: String

) {

    fun store(
        file: MultipartFile,
        folder: String
    ): String {

        if (file.isEmpty) {
            throw IllegalArgumentException("File cannot be empty")
        }

        if (file.size > 10 * 1024 * 1024) {
            throw IllegalArgumentException(
                "File size cannot exceed 10 MB"
            )
        }

        val originalFileName =
            file.originalFilename
                ?.trim()
                ?.lowercase()

        val extensionFromName =
            originalFileName
                ?.substringAfterLast('.', "")
                ?.takeIf { it.isNotBlank() && it != originalFileName }

        val extension = when {

            extensionFromName in setOf(
                "jpg",
                "jpeg",
                "png",
                "webp",
                "pdf"
            ) -> extensionFromName

            file.contentType == "image/jpeg" ->
                "jpg"

            file.contentType == "image/png" ->
                "png"

            file.contentType == "image/webp" ->
                "webp"

            file.contentType == "application/pdf" ->
                "pdf"

            else ->
                throw IllegalArgumentException(
                    "Unsupported file type: " +
                            "${file.contentType}, " +
                            "filename: $originalFileName"
                )
        }

        val finalExtension =
            if (extension == "jpeg") {
                "jpg"
            } else {
                extension
            }

        val fileName =
            "${UUID.randomUUID()}.$finalExtension"

        val directory: Path =
            Path.of(uploadDir, folder)

        Files.createDirectories(directory)

        val target =
            directory.resolve(fileName)

        file.inputStream.use { inputStream ->

            Files.copy(
                inputStream,
                target,
                StandardCopyOption.REPLACE_EXISTING
            )
        }

        return target.toString()
    }
}