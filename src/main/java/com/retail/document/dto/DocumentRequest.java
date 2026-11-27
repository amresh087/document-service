package com.retail.document.dto;

import lombok.Data;

@Data
public class DocumentRequest {
    private String name;
    private String type;
    private String tenant;
    private String transactionTypeCode;
    private String mappingType;
    private String outputFormat;
    private String direction;
    private String version;
    private String status;
    private String contentType;
}
