package com.ceci.japp.company.service;

import com.ceci.japp.dto.CompanyDto;
import com.ceci.japp.entity.Company;

import java.util.List;

public interface ICompanyService {

    List<CompanyDto> getAllCompanies();
}
