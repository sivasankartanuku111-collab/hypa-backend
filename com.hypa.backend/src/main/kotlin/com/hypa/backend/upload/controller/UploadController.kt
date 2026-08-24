package com.hypa.backend.upload.controller

import com.hypa.backend.upload.dto.UploadResponse
import com.hypa.backend.upload.service.UploadService
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/v1/upload")
class UploadController(
    private val uploadService: UploadService
) {

    @GetMapping("/test")
    fun test() = "Upload API Working"

    @PostMapping(
        value = [""],
        consumes = [MediaType.MULTIPART_FORM_DATA_VALUE]
    )
    fun upload(
        @RequestPart("file") file: MultipartFile,
        @RequestPart("folder") folder: String
    ): UploadResponse {

        val url = uploadService.uploadImage(file, folder)

        return UploadResponse(url)
    }
}