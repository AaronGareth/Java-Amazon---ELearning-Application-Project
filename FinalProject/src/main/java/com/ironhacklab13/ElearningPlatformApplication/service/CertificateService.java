package com.ironhacklab13.ElearningPlatformApplication.service;
import com.ironhacklab13.ElearningPlatformApplication.model.Certificate;
import java.util.List;
public interface CertificateService { List<Certificate> findByStudent(Long studentId); Certificate findById(Long id); Certificate findByCode(String code); Certificate generate(Long studentId, Long courseId); void revoke(Long id); }
