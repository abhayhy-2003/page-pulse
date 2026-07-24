package com.abhay.pagepulse.service;

import com.abhay.pagepulse.dto.AuditResponse;

public interface AuditService {

    AuditResponse audit(String url);

}