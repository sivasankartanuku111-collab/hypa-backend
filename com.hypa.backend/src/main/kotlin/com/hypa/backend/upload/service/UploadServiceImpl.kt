package com.hypa.backend.upload.service

import com.cloudinary.Cloudinary
import org.springframework.stereotype.Service
import org.springframework.web.multipart.MultipartFile

@Service
class UploadServiceImpl(
    private val cloudinary: Cloudinary
) : UploadService {

    override fun uploadImage(
        file: MultipartFile,
        folder: String
    ): String {

        val result = cloudinary.uploader().upload(
            file.bytes,
            mapOf("folder" to folder)
        )

        return result["secure_url"].toString()
    }
}