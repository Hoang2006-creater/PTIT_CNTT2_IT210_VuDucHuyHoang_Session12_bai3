package com.re.session12_bai3;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfo {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @Value("${hospital.db.ip}")
    private String hospitalDbIp;

    @PostConstruct
    public void printHospitalInfo() {
        System.out.println("Tên bệnh viện: " + hospitalName);
        System.out.println("Hotline: " + hospitalHotline);
        System.out.println("Địa chỉ IP Database: " + hospitalDbIp);
    }
}