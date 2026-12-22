package com.my.pharmacy_.back.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class KakaoApiResponseDto {
    @JsonProperty("documents")
    private List<DocumetDto> documetDtoList;
    @JsonProperty("meta")
    private MetaDto metaDto;
}
