package com.imranproject.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.imranproject.rest.repository.AutoLoanStaging;
import com.imranproject.rest.repository.AutoLoanStagingRepository;

@Service
public class AutoLoanStagingService {
	
	private final AutoLoanStagingRepository autoLoanRepository;
	
	@Autowired
	public AutoLoanStagingService(AutoLoanStagingRepository autoLoanRepo) {
		this.autoLoanRepository = autoLoanRepo;
	}
	
    /**
     * Fetch a AutoLoanStaging by agreement number.
     *
     * @param agreementNo The agreement number
     * @return AutoLoanStaging if found
     * @throws AutoLoanStagingNotFoundException if not found
     */
	
	public AutoLoanStaging getAutoLoanStagingByAgreementid(String agreementid) {
		return autoLoanRepository.fetchByAgreementId(agreementid)
				.orElseThrow(() -> new RuntimeException("Agreement not found with agreementid: " + agreementid));
	}
	
	
}
