package com.example.session11.service.impl;

import com.example.session11.dto.PatientRequest;
import com.example.session11.entity.Patient;
import com.example.session11.repository.PatientRepository;
import com.example.session11.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @Override
    public void addPatient(PatientRequest request) {

        log.info("Nhận yêu cầu thêm bệnh nhân: {}", request.getName());

        if (request.getAge() > 120) {
            log.warn("Tuổi bệnh nhân bất thường: {} tuổi", request.getAge());
        }

        patientRepository.save(Patient.builder()
                        .name(request.getName())
                        .age(request.getAge())
                .build());

    }
}
