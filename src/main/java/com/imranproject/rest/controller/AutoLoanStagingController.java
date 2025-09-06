package com.imranproject.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.imranproject.rest.repository.AutoLoanStaging;
import com.imranproject.rest.service.AutoLoanStagingService;

@RestController
@RequestMapping("/api/callmethod")
public class AutoLoanStagingController {
	
	private final AutoLoanStagingService autoLoanService;
	
	@Autowired
	public AutoLoanStagingController(AutoLoanStagingService autoService) {
		this.autoLoanService = autoService;
	}
	
	/**
     * Fetch a auto loan staging data based on agreement number sent in the request body.
     * 
     * @param request containing agreementNo
     * @return the auto loan staging
     */
	
	@PostMapping("/records")
	public ResponseEntity<AutoLoanStaging> getResults(@RequestBody ApiRequest api){
		AutoLoanStaging staging = autoLoanService.getAutoLoanStagingByAgreementid(api.agreementid);
		return ResponseEntity.ok(staging);
	}
	
}
