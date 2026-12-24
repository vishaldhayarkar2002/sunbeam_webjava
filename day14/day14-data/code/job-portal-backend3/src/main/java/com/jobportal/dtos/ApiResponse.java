package com.jobportal.dtos;

import java.time.LocalDateTime;

//ApiResp DTO(status : failure , timestamp , message)
public record ApiResponse(String status,LocalDateTime timeStamp,String message
		) {

}
