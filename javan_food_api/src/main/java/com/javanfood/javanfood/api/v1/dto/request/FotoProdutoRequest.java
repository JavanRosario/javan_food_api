package com.javanfood.javanfood.api.v1.dto.request;

import com.javanfood.javanfood.core.validation.anotations.FileContentType;
import com.javanfood.javanfood.core.validation.anotations.FileSize;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;

@Data
public class FotoProdutoRequest {
    @NotNull
    @FileSize(max = "50MB")
    @FileContentType(types = {MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_PNG_VALUE})
    private MultipartFile multipartFile;

    @NotBlank
    private String descricao;
}
