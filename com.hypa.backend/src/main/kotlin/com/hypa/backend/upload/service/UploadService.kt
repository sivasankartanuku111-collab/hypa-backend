package com.hypa.backend.upload.service

import org.springframework.web.multipart.MultipartFile

interface UploadService {

    fun uploadImage(
        file: MultipartFile,
        folder: String
    ): String
}