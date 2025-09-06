package com.imranproject.rest.repository;

import java.math.BigDecimal;
import java.util.*;

import jakarta.persistence.*;

@Entity
@Table(name = "clone_auto_loan_staging")
public class AutoLoanStaging {
	
    private String branchdesc;
    @Column(name = "desc_prm")
    private String descPrm;
    private String productflag;
    private String brokername;
    @Id
    private String agreementid;
    private String supplierdesc;
    private String firstsource;
    private Date disbursaldate;
    private BigDecimal pretaxirr;
    private BigDecimal tenure;
    private BigDecimal assetcost;
    private BigDecimal procfee;
    private BigDecimal advemifromdealer;
    private BigDecimal advemifromcust;
    private BigDecimal ploughbk;
    @Column(name = "margin_money")
    private BigDecimal marginMoney;
    private BigDecimal disbursalamount;
    @Column(name = "net_disbursment")
    private BigDecimal netDisbursment;
    private BigDecimal supplierid;
    private BigDecimal branchid;
    @Column(name = "description_prm_code")
    private String descriptionPrmCode;
    private String imauthdate;
    private String status;
    private BigDecimal effrate;
    private BigDecimal advanceinstl;
    private String make;
    private String assetdesc;
    private BigDecimal manufacturerid;
    private String manufacturerdesc;
    private BigDecimal schemeid;
    private String schemedesc;
    @Column(name = "gross_ltv")
    private BigDecimal grossLtv;
    @Column(name = "net_ltv")
    private BigDecimal netLtv;
    @Column(name = "pa_ins_premium")
    private BigDecimal paInsPremium;
    @Column(name = "ew_ins_premium")
    private BigDecimal ewInsPremium;
    @Column(name = "cp_ins_premium")
    private BigDecimal cpInsPremium;
    @Column(name = "transaction_fees_bank")
    private BigDecimal transactionFeesBank;
    private String customername;
    private String ltsno;
    private BigDecimal promotionid;
    private String promotiondesc;
    @Column(name = "comp_name")
    private String compName;
    @Column(name = "cibil_score")
    private BigDecimal cibilScore;
    @Column(name = "agreement_no")
    private String agreementNo;
    @Column(name = "old_agreement_no")
    private String oldAgreementNo;
    @Column(name = "disbursal_date")
    private String disbursalDateStr;
    private BigDecimal amtfin;
    @Column(name = "agreement_amount")
    private BigDecimal agreementAmount;
    @Column(name = "account_no_c")
    private String accountNoC;
    @Column(name = "internal_external_c")
    private String internalExternalC;
    @Column(name = "laa_product_id_c")
    private String laaProductIdC;
    @Column(name = "product_name")
    private String productName;
    @Column(name = "constitution_final")
    private String constitutionFinal;
    private Long id;
    @Column(name = "amtfin_los")
    private BigDecimal amtfinLos;
    private BigDecimal wirr;
    @Column(name = "prm_code")
    private String prmCode;
    private String pdd;
    private Date loginDate;
    @Column(name = "vendor_code")
    private String vendorCode;
    private String vendor5digit;
    private String vendorCodePos;
    private BigDecimal vendorMasterId;
    @Column(name = "cnc_top_up_amt")
    private Integer cncTopUpAmt;
    private String region;
    private String gstregisteredstatus;
    private String product;
    private BigDecimal wirrGreater10lakh;
    private BigDecimal wirrLess10lakh;
    private BigDecimal totalDsaBussinessVolume;
    private BigDecimal totalBussinessVolumeUsedCar;
    @Column(name = "load_transaction_id")
    private Long loadTransactionId;
    @Column(name = "hold_status_vendorMaster")
    private String holdStatusVendorMaster;
    private String compostionFlag;
    @Column(name = "companyTypeIndvid")
    private String companyTypeIndvid;
    private Long hdfcBranchId;
    private String city;
    private String pos;
    private String zone;
    private String hdfcBranchDesc;
    private String zonalHead;
    private String regionHead;
    private String regionDesc;
    private String state;
    private String slabRecoveryStatus;
    private Long cases;
    private String type;
    @Column(name = "PolicyName")
    private String policyName;
    
    
	public String getBranchdesc() {
		return branchdesc;
	}
	public void setBranchdesc(String branchdesc) {
		this.branchdesc = branchdesc;
	}
	public String getDescPrm() {
		return descPrm;
	}
	public void setDescPrm(String descPrm) {
		this.descPrm = descPrm;
	}
	public String getProductflag() {
		return productflag;
	}
	public void setProductflag(String productflag) {
		this.productflag = productflag;
	}
	public String getBrokername() {
		return brokername;
	}
	public void setBrokername(String brokername) {
		this.brokername = brokername;
	}
	public String getAgreementid() {
		return agreementid;
	}
	public void setAgreementid(String agreementid) {
		this.agreementid = agreementid;
	}
	public String getSupplierdesc() {
		return supplierdesc;
	}
	public void setSupplierdesc(String supplierdesc) {
		this.supplierdesc = supplierdesc;
	}
	public String getFirstsource() {
		return firstsource;
	}
	public void setFirstsource(String firstsource) {
		this.firstsource = firstsource;
	}
	public Date getDisbursaldate() {
		return disbursaldate;
	}
	public void setDisbursaldate(Date disbursaldate) {
		this.disbursaldate = disbursaldate;
	}
	public BigDecimal getPretaxirr() {
		return pretaxirr;
	}
	public void setPretaxirr(BigDecimal pretaxirr) {
		this.pretaxirr = pretaxirr;
	}
	public BigDecimal getTenure() {
		return tenure;
	}
	public void setTenure(BigDecimal tenure) {
		this.tenure = tenure;
	}
	public BigDecimal getAssetcost() {
		return assetcost;
	}
	public void setAssetcost(BigDecimal assetcost) {
		this.assetcost = assetcost;
	}
	public BigDecimal getProcfee() {
		return procfee;
	}
	public void setProcfee(BigDecimal procfee) {
		this.procfee = procfee;
	}
	public BigDecimal getAdvemifromdealer() {
		return advemifromdealer;
	}
	public void setAdvemifromdealer(BigDecimal advemifromdealer) {
		this.advemifromdealer = advemifromdealer;
	}
	public BigDecimal getAdvemifromcust() {
		return advemifromcust;
	}
	public void setAdvemifromcust(BigDecimal advemifromcust) {
		this.advemifromcust = advemifromcust;
	}
	public BigDecimal getPloughbk() {
		return ploughbk;
	}
	public void setPloughbk(BigDecimal ploughbk) {
		this.ploughbk = ploughbk;
	}
	public BigDecimal getMarginMoney() {
		return marginMoney;
	}
	public void setMarginMoney(BigDecimal marginMoney) {
		this.marginMoney = marginMoney;
	}
	public BigDecimal getDisbursalamount() {
		return disbursalamount;
	}
	public void setDisbursalamount(BigDecimal disbursalamount) {
		this.disbursalamount = disbursalamount;
	}
	public BigDecimal getNetDisbursment() {
		return netDisbursment;
	}
	public void setNetDisbursment(BigDecimal netDisbursment) {
		this.netDisbursment = netDisbursment;
	}
	public BigDecimal getSupplierid() {
		return supplierid;
	}
	public void setSupplierid(BigDecimal supplierid) {
		this.supplierid = supplierid;
	}
	public BigDecimal getBranchid() {
		return branchid;
	}
	public void setBranchid(BigDecimal branchid) {
		this.branchid = branchid;
	}
	public String getDescriptionPrmCode() {
		return descriptionPrmCode;
	}
	public void setDescriptionPrmCode(String descriptionPrmCode) {
		this.descriptionPrmCode = descriptionPrmCode;
	}
	public String getImauthdate() {
		return imauthdate;
	}
	public void setImauthdate(String imauthdate) {
		this.imauthdate = imauthdate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public BigDecimal getEffrate() {
		return effrate;
	}
	public void setEffrate(BigDecimal effrate) {
		this.effrate = effrate;
	}
	public BigDecimal getAdvanceinstl() {
		return advanceinstl;
	}
	public void setAdvanceinstl(BigDecimal advanceinstl) {
		this.advanceinstl = advanceinstl;
	}
	public String getMake() {
		return make;
	}
	public void setMake(String make) {
		this.make = make;
	}
	public String getAssetdesc() {
		return assetdesc;
	}
	public void setAssetdesc(String assetdesc) {
		this.assetdesc = assetdesc;
	}
	public BigDecimal getManufacturerid() {
		return manufacturerid;
	}
	public void setManufacturerid(BigDecimal manufacturerid) {
		this.manufacturerid = manufacturerid;
	}
	public String getManufacturerdesc() {
		return manufacturerdesc;
	}
	public void setManufacturerdesc(String manufacturerdesc) {
		this.manufacturerdesc = manufacturerdesc;
	}
	public BigDecimal getSchemeid() {
		return schemeid;
	}
	public void setSchemeid(BigDecimal schemeid) {
		this.schemeid = schemeid;
	}
	public String getSchemedesc() {
		return schemedesc;
	}
	public void setSchemedesc(String schemedesc) {
		this.schemedesc = schemedesc;
	}
	public BigDecimal getGrossLtv() {
		return grossLtv;
	}
	public void setGrossLtv(BigDecimal grossLtv) {
		this.grossLtv = grossLtv;
	}
	public BigDecimal getNetLtv() {
		return netLtv;
	}
	public void setNetLtv(BigDecimal netLtv) {
		this.netLtv = netLtv;
	}
	public BigDecimal getPaInsPremium() {
		return paInsPremium;
	}
	public void setPaInsPremium(BigDecimal paInsPremium) {
		this.paInsPremium = paInsPremium;
	}
	public BigDecimal getEwInsPremium() {
		return ewInsPremium;
	}
	public void setEwInsPremium(BigDecimal ewInsPremium) {
		this.ewInsPremium = ewInsPremium;
	}
	public BigDecimal getCpInsPremium() {
		return cpInsPremium;
	}
	public void setCpInsPremium(BigDecimal cpInsPremium) {
		this.cpInsPremium = cpInsPremium;
	}
	public BigDecimal getTransactionFeesBank() {
		return transactionFeesBank;
	}
	public void setTransactionFeesBank(BigDecimal transactionFeesBank) {
		this.transactionFeesBank = transactionFeesBank;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getLtsno() {
		return ltsno;
	}
	public void setLtsno(String ltsno) {
		this.ltsno = ltsno;
	}
	public BigDecimal getPromotionid() {
		return promotionid;
	}
	public void setPromotionid(BigDecimal promotionid) {
		this.promotionid = promotionid;
	}
	public String getPromotiondesc() {
		return promotiondesc;
	}
	public void setPromotiondesc(String promotiondesc) {
		this.promotiondesc = promotiondesc;
	}
	public String getCompName() {
		return compName;
	}
	public void setCompName(String compName) {
		this.compName = compName;
	}
	public BigDecimal getCibilScore() {
		return cibilScore;
	}
	public void setCibilScore(BigDecimal cibilScore) {
		this.cibilScore = cibilScore;
	}
	public String getAgreementNo() {
		return agreementNo;
	}
	public void setAgreementNo(String agreementNo) {
		this.agreementNo = agreementNo;
	}
	public String getOldAgreementNo() {
		return oldAgreementNo;
	}
	public void setOldAgreementNo(String oldAgreementNo) {
		this.oldAgreementNo = oldAgreementNo;
	}
	public String getDisbursalDateStr() {
		return disbursalDateStr;
	}
	public void setDisbursalDateStr(String disbursalDateStr) {
		this.disbursalDateStr = disbursalDateStr;
	}
	public BigDecimal getAmtfin() {
		return amtfin;
	}
	public void setAmtfin(BigDecimal amtfin) {
		this.amtfin = amtfin;
	}
	public BigDecimal getAgreementAmount() {
		return agreementAmount;
	}
	public void setAgreementAmount(BigDecimal agreementAmount) {
		this.agreementAmount = agreementAmount;
	}
	public String getAccountNoC() {
		return accountNoC;
	}
	public void setAccountNoC(String accountNoC) {
		this.accountNoC = accountNoC;
	}
	public String getInternalExternalC() {
		return internalExternalC;
	}
	public void setInternalExternalC(String internalExternalC) {
		this.internalExternalC = internalExternalC;
	}
	public String getLaaProductIdC() {
		return laaProductIdC;
	}
	public void setLaaProductIdC(String laaProductIdC) {
		this.laaProductIdC = laaProductIdC;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public String getConstitutionFinal() {
		return constitutionFinal;
	}
	public void setConstitutionFinal(String constitutionFinal) {
		this.constitutionFinal = constitutionFinal;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public BigDecimal getAmtfinLos() {
		return amtfinLos;
	}
	public void setAmtfinLos(BigDecimal amtfinLos) {
		this.amtfinLos = amtfinLos;
	}
	public BigDecimal getWirr() {
		return wirr;
	}
	public void setWirr(BigDecimal wirr) {
		this.wirr = wirr;
	}
	public String getPrmCode() {
		return prmCode;
	}
	public void setPrmCode(String prmCode) {
		this.prmCode = prmCode;
	}
	public String getPdd() {
		return pdd;
	}
	public void setPdd(String pdd) {
		this.pdd = pdd;
	}
	public Date getLoginDate() {
		return loginDate;
	}
	public void setLoginDate(Date loginDate) {
		this.loginDate = loginDate;
	}
	public String getVendorCode() {
		return vendorCode;
	}
	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}
	public String getVendor5digit() {
		return vendor5digit;
	}
	public void setVendor5digit(String vendor5digit) {
		this.vendor5digit = vendor5digit;
	}
	public String getVendorCodePos() {
		return vendorCodePos;
	}
	public void setVendorCodePos(String vendorCodePos) {
		this.vendorCodePos = vendorCodePos;
	}
	public BigDecimal getVendorMasterId() {
		return vendorMasterId;
	}
	public void setVendorMasterId(BigDecimal vendorMasterId) {
		this.vendorMasterId = vendorMasterId;
	}
	public Integer getCncTopUpAmt() {
		return cncTopUpAmt;
	}
	public void setCncTopUpAmt(Integer cncTopUpAmt) {
		this.cncTopUpAmt = cncTopUpAmt;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getGstregisteredstatus() {
		return gstregisteredstatus;
	}
	public void setGstregisteredstatus(String gstregisteredstatus) {
		this.gstregisteredstatus = gstregisteredstatus;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public BigDecimal getWirrGreater10lakh() {
		return wirrGreater10lakh;
	}
	public void setWirrGreater10lakh(BigDecimal wirrGreater10lakh) {
		this.wirrGreater10lakh = wirrGreater10lakh;
	}
	public BigDecimal getWirrLess10lakh() {
		return wirrLess10lakh;
	}
	public void setWirrLess10lakh(BigDecimal wirrLess10lakh) {
		this.wirrLess10lakh = wirrLess10lakh;
	}
	public BigDecimal getTotalDsaBussinessVolume() {
		return totalDsaBussinessVolume;
	}
	public void setTotalDsaBussinessVolume(BigDecimal totalDsaBussinessVolume) {
		this.totalDsaBussinessVolume = totalDsaBussinessVolume;
	}
	public BigDecimal getTotalBussinessVolumeUsedCar() {
		return totalBussinessVolumeUsedCar;
	}
	public void setTotalBussinessVolumeUsedCar(BigDecimal totalBussinessVolumeUsedCar) {
		this.totalBussinessVolumeUsedCar = totalBussinessVolumeUsedCar;
	}
	public Long getLoadTransactionId() {
		return loadTransactionId;
	}
	public void setLoadTransactionId(Long loadTransactionId) {
		this.loadTransactionId = loadTransactionId;
	}
	public String getHoldStatusVendorMaster() {
		return holdStatusVendorMaster;
	}
	public void setHoldStatusVendorMaster(String holdStatusVendorMaster) {
		this.holdStatusVendorMaster = holdStatusVendorMaster;
	}
	public String getCompostionFlag() {
		return compostionFlag;
	}
	public void setCompostionFlag(String compostionFlag) {
		this.compostionFlag = compostionFlag;
	}
	public String getCompanyTypeIndvid() {
		return companyTypeIndvid;
	}
	public void setCompanyTypeIndvid(String companyTypeIndvid) {
		this.companyTypeIndvid = companyTypeIndvid;
	}
	public Long getHdfcBranchId() {
		return hdfcBranchId;
	}
	public void setHdfcBranchId(Long hdfcBranchId) {
		this.hdfcBranchId = hdfcBranchId;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getPos() {
		return pos;
	}
	public void setPos(String pos) {
		this.pos = pos;
	}
	public String getZone() {
		return zone;
	}
	public void setZone(String zone) {
		this.zone = zone;
	}
	public String getHdfcBranchDesc() {
		return hdfcBranchDesc;
	}
	public void setHdfcBranchDesc(String hdfcBranchDesc) {
		this.hdfcBranchDesc = hdfcBranchDesc;
	}
	public String getZonalHead() {
		return zonalHead;
	}
	public void setZonalHead(String zonalHead) {
		this.zonalHead = zonalHead;
	}
	public String getRegionHead() {
		return regionHead;
	}
	public void setRegionHead(String regionHead) {
		this.regionHead = regionHead;
	}
	public String getRegionDesc() {
		return regionDesc;
	}
	public void setRegionDesc(String regionDesc) {
		this.regionDesc = regionDesc;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getSlabRecoveryStatus() {
		return slabRecoveryStatus;
	}
	public void setSlabRecoveryStatus(String slabRecoveryStatus) {
		this.slabRecoveryStatus = slabRecoveryStatus;
	}
	public Long getCases() {
		return cases;
	}
	public void setCases(Long cases) {
		this.cases = cases;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getPolicyName() {
		return policyName;
	}
	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

}
