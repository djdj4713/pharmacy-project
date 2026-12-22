package com.my.pharmacy_.back.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DocumetDto {
    @JsonProperty("id")
    private String placeID;
    @JsonProperty("place_name")
    private String placeName;
    @JsonProperty("address_name")
    private String addressName;
    @JsonProperty("phone")
    private String phone;
    @JsonProperty("x")
    private double longitude;
    @JsonProperty("y")
    private double latitude;
    @JsonProperty("distance")
    private double distance;

}
