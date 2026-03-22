package com.ceci.japp.company.controller;


import com.ceci.japp.dto.CompanyDto;
import com.ceci.japp.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path={"/companies"})
@RequiredArgsConstructor
//@CrossOrigin(origins= {"http://localhost:5173"})
public class CompanyController {

    private final ICompanyService companyService;

//    @Autowired
//    public CompanyController(ICompanyService companyService){
//        this.companyService = companyService;
//    }

    @GetMapping(version="1.0")
    public ResponseEntity<List<CompanyDto>> getCompanyList(){
        List<CompanyDto> companyList = companyService.getAllCompanies();
        return ResponseEntity.status(HttpStatus.OK).body(companyList);
    }

    @GetMapping(version="2.0+")
    public ResponseEntity<List<CompanyDto>> getCompanyList2(){
        List<CompanyDto> companyList = companyService.getAllCompanies();
        return ResponseEntity.status(HttpStatus.OK).body(companyList);
    }
}
