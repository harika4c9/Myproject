package com.example.RevHireproject.service;

import com.example.RevHireproject.dao.CertificationDAO;
import com.example.RevHireproject.dao.implementation.CertificationDAOImpl;
import com.example.RevHireproject.models.Certification;

import java.util.List;

public class CertificationService {
    private CertificationDAO certDAO = new CertificationDAOImpl();
    

    public boolean addCertification(Certification cert) {
        return certDAO.addCertification(cert);
    }

    public List<Certification> getCertifications(int userId) {
        return certDAO.getCertificationsByUserId(userId);
    }

    public boolean removeCertification(int certId) {
        return certDAO.deleteCertification(certId);
    }
}