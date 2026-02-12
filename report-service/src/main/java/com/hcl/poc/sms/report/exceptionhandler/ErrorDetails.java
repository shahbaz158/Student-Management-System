package com.hcl.poc.sms.report.exceptionhandler;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorDetails {

    private int errorCode;
    private String errorMessage;
    private String errorDescription;

}
