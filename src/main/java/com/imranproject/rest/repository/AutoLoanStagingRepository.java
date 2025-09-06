package com.imranproject.rest.repository;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AutoLoanStagingRepository extends JpaRepository<AutoLoanStaging, String>{
	
	// custom function
	@Query("select a from AutoLoanStaging a where agreementid = :agreementid")
	Optional<AutoLoanStaging> fetchByAgreementId(@Param("agreementid") String agreementid);

}
