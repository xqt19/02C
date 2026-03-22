package com.ceci.japp.company.service.impl;

import com.ceci.japp.dto.CompanyDto;
import com.ceci.japp.entity.Company;
import com.ceci.japp.repository.CompanyRepository;
import com.ceci.japp.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements ICompanyService {

    public final CompanyRepository companyRepository;

//    public CompanyServiceImpl(CompanyRepository companyRepository){
//        this.companyRepository = companyRepository;
//    }



    @Override
    public List<CompanyDto> getAllCompanies() {
        List<Company> companyList = companyRepository.findAll();
        return companyList.stream().map(this::transformToDto).toList();
    }

    private CompanyDto transformToDto(Company company){
        return new CompanyDto(company.getId(), company.getName(), company.getLogo(), company.getIndustry(),
                company.getSize(),company.getRating(),company.getLocations(),company.getFounded(),
                company.getDescription(), company.getEmployees(),company.getWebsite(),company.getCreatedAt());
    }
}
