package com.example.RevHireproject.dao;

import com.example.RevHireproject.models.Certification;
import java.util.List;

public interface CertificationDAO {
    boolean addCertification(Certification cert);
    List<Certification> getCertificationsByUserId(int userId);
    boolean deleteCertification(int certId);
}