/**
 * JPSOAP_HotelRatePlanContract.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanContract  extends es.juniper.www.webservice._2007.JPSOAP_Contract  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_Ages ages;

    private es.juniper.www.webservice._2007.JPSOAP_ContractRestrictions contractRestrictions;

    private es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanRate[] rates;

    private es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanTax[] taxes;

    private es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicy[] cancellationPolicies;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSupplement[] supplements;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOffer[] offers;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRestriction[] restrictions;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText[][] specialNotes;

    private es.juniper.www.webservice._2007.JPSOAP_ContractType contractType;  // attribute

    private boolean comissionable;  // attribute

    private double comissionPercent;  // attribute

    private double comissionTaxPercent;  // attribute

    private java.lang.String currency;  // attribute

    private boolean recommendedPrices;  // attribute

    private java.util.Date bookingFrom;  // attribute

    private java.util.Date bookingTo;  // attribute

    private boolean directPayment;  // attribute

    private boolean extranetContract;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_ApplicationTypeOffer applicationTypeOffer;  // attribute

    public JPSOAP_HotelRatePlanContract() {
    }

    public JPSOAP_HotelRatePlanContract(
           java.lang.String code,
           java.lang.String hotelCode,
           java.lang.String hotelCodeEncrypt,
           boolean active,
           boolean delta,
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_ContractType contractType,
           boolean comissionable,
           double comissionPercent,
           double comissionTaxPercent,
           java.lang.String currency,
           boolean recommendedPrices,
           java.util.Date bookingFrom,
           java.util.Date bookingTo,
           boolean directPayment,
           boolean extranetContract,
           es.juniper.www.webservice._2007.JPSOAP_ApplicationTypeOffer applicationTypeOffer,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           es.juniper.www.webservice._2007.JPSOAP_ContractRestrictions contractRestrictions,
           es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanRate[] rates,
           es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanTax[] taxes,
           es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicy[] cancellationPolicies,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSupplement[] supplements,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOffer[] offers,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRestriction[] restrictions,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText[][] specialNotes) {
        super(
            code,
            hotelCode,
            hotelCodeEncrypt,
            active,
            delta,
            name);
        this.contractType = contractType;
        this.comissionable = comissionable;
        this.comissionPercent = comissionPercent;
        this.comissionTaxPercent = comissionTaxPercent;
        this.currency = currency;
        this.recommendedPrices = recommendedPrices;
        this.bookingFrom = bookingFrom;
        this.bookingTo = bookingTo;
        this.directPayment = directPayment;
        this.extranetContract = extranetContract;
        this.applicationTypeOffer = applicationTypeOffer;
        this.ages = ages;
        this.contractRestrictions = contractRestrictions;
        this.rates = rates;
        this.taxes = taxes;
        this.cancellationPolicies = cancellationPolicies;
        this.supplements = supplements;
        this.offers = offers;
        this.restrictions = restrictions;
        this.specialNotes = specialNotes;
    }


    /**
     * Gets the ages value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return ages
     */
    public es.juniper.www.webservice._2007.JPSOAP_Ages getAges() {
        return ages;
    }


    /**
     * Sets the ages value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param ages
     */
    public void setAges(es.juniper.www.webservice._2007.JPSOAP_Ages ages) {
        this.ages = ages;
    }


    /**
     * Gets the contractRestrictions value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return contractRestrictions
     */
    public es.juniper.www.webservice._2007.JPSOAP_ContractRestrictions getContractRestrictions() {
        return contractRestrictions;
    }


    /**
     * Sets the contractRestrictions value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param contractRestrictions
     */
    public void setContractRestrictions(es.juniper.www.webservice._2007.JPSOAP_ContractRestrictions contractRestrictions) {
        this.contractRestrictions = contractRestrictions;
    }


    /**
     * Gets the rates value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return rates
     */
    public es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanRate[] getRates() {
        return rates;
    }


    /**
     * Sets the rates value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param rates
     */
    public void setRates(es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanRate[] rates) {
        this.rates = rates;
    }


    /**
     * Gets the taxes value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return taxes
     */
    public es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanTax[] getTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param taxes
     */
    public void setTaxes(es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanTax[] taxes) {
        this.taxes = taxes;
    }


    /**
     * Gets the cancellationPolicies value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return cancellationPolicies
     */
    public es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicy[] getCancellationPolicies() {
        return cancellationPolicies;
    }


    /**
     * Sets the cancellationPolicies value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param cancellationPolicies
     */
    public void setCancellationPolicies(es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicy[] cancellationPolicies) {
        this.cancellationPolicies = cancellationPolicies;
    }


    /**
     * Gets the supplements value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return supplements
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSupplement[] getSupplements() {
        return supplements;
    }


    /**
     * Sets the supplements value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param supplements
     */
    public void setSupplements(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSupplement[] supplements) {
        this.supplements = supplements;
    }


    /**
     * Gets the offers value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return offers
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOffer[] getOffers() {
        return offers;
    }


    /**
     * Sets the offers value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param offers
     */
    public void setOffers(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOffer[] offers) {
        this.offers = offers;
    }


    /**
     * Gets the restrictions value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return restrictions
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRestriction[] getRestrictions() {
        return restrictions;
    }


    /**
     * Sets the restrictions value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param restrictions
     */
    public void setRestrictions(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRestriction[] restrictions) {
        this.restrictions = restrictions;
    }


    /**
     * Gets the specialNotes value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return specialNotes
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText[][] getSpecialNotes() {
        return specialNotes;
    }


    /**
     * Sets the specialNotes value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param specialNotes
     */
    public void setSpecialNotes(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText[][] specialNotes) {
        this.specialNotes = specialNotes;
    }


    /**
     * Gets the contractType value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return contractType
     */
    public es.juniper.www.webservice._2007.JPSOAP_ContractType getContractType() {
        return contractType;
    }


    /**
     * Sets the contractType value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param contractType
     */
    public void setContractType(es.juniper.www.webservice._2007.JPSOAP_ContractType contractType) {
        this.contractType = contractType;
    }


    /**
     * Gets the comissionable value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return comissionable
     */
    public boolean isComissionable() {
        return comissionable;
    }


    /**
     * Sets the comissionable value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param comissionable
     */
    public void setComissionable(boolean comissionable) {
        this.comissionable = comissionable;
    }


    /**
     * Gets the comissionPercent value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return comissionPercent
     */
    public double getComissionPercent() {
        return comissionPercent;
    }


    /**
     * Sets the comissionPercent value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param comissionPercent
     */
    public void setComissionPercent(double comissionPercent) {
        this.comissionPercent = comissionPercent;
    }


    /**
     * Gets the comissionTaxPercent value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return comissionTaxPercent
     */
    public double getComissionTaxPercent() {
        return comissionTaxPercent;
    }


    /**
     * Sets the comissionTaxPercent value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param comissionTaxPercent
     */
    public void setComissionTaxPercent(double comissionTaxPercent) {
        this.comissionTaxPercent = comissionTaxPercent;
    }


    /**
     * Gets the currency value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the recommendedPrices value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return recommendedPrices
     */
    public boolean isRecommendedPrices() {
        return recommendedPrices;
    }


    /**
     * Sets the recommendedPrices value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param recommendedPrices
     */
    public void setRecommendedPrices(boolean recommendedPrices) {
        this.recommendedPrices = recommendedPrices;
    }


    /**
     * Gets the bookingFrom value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return bookingFrom
     */
    public java.util.Date getBookingFrom() {
        return bookingFrom;
    }


    /**
     * Sets the bookingFrom value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param bookingFrom
     */
    public void setBookingFrom(java.util.Date bookingFrom) {
        this.bookingFrom = bookingFrom;
    }


    /**
     * Gets the bookingTo value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return bookingTo
     */
    public java.util.Date getBookingTo() {
        return bookingTo;
    }


    /**
     * Sets the bookingTo value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param bookingTo
     */
    public void setBookingTo(java.util.Date bookingTo) {
        this.bookingTo = bookingTo;
    }


    /**
     * Gets the directPayment value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return directPayment
     */
    public boolean isDirectPayment() {
        return directPayment;
    }


    /**
     * Sets the directPayment value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param directPayment
     */
    public void setDirectPayment(boolean directPayment) {
        this.directPayment = directPayment;
    }


    /**
     * Gets the extranetContract value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return extranetContract
     */
    public boolean isExtranetContract() {
        return extranetContract;
    }


    /**
     * Sets the extranetContract value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param extranetContract
     */
    public void setExtranetContract(boolean extranetContract) {
        this.extranetContract = extranetContract;
    }


    /**
     * Gets the applicationTypeOffer value for this JPSOAP_HotelRatePlanContract.
     * 
     * @return applicationTypeOffer
     */
    public es.juniper.www.webservice._2007.JPSOAP_ApplicationTypeOffer getApplicationTypeOffer() {
        return applicationTypeOffer;
    }


    /**
     * Sets the applicationTypeOffer value for this JPSOAP_HotelRatePlanContract.
     * 
     * @param applicationTypeOffer
     */
    public void setApplicationTypeOffer(es.juniper.www.webservice._2007.JPSOAP_ApplicationTypeOffer applicationTypeOffer) {
        this.applicationTypeOffer = applicationTypeOffer;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanContract)) return false;
        JPSOAP_HotelRatePlanContract other = (JPSOAP_HotelRatePlanContract) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.ages==null && other.getAges()==null) || 
             (this.ages!=null &&
              this.ages.equals(other.getAges()))) &&
            ((this.contractRestrictions==null && other.getContractRestrictions()==null) || 
             (this.contractRestrictions!=null &&
              this.contractRestrictions.equals(other.getContractRestrictions()))) &&
            ((this.rates==null && other.getRates()==null) || 
             (this.rates!=null &&
              java.util.Arrays.equals(this.rates, other.getRates()))) &&
            ((this.taxes==null && other.getTaxes()==null) || 
             (this.taxes!=null &&
              java.util.Arrays.equals(this.taxes, other.getTaxes()))) &&
            ((this.cancellationPolicies==null && other.getCancellationPolicies()==null) || 
             (this.cancellationPolicies!=null &&
              java.util.Arrays.equals(this.cancellationPolicies, other.getCancellationPolicies()))) &&
            ((this.supplements==null && other.getSupplements()==null) || 
             (this.supplements!=null &&
              java.util.Arrays.equals(this.supplements, other.getSupplements()))) &&
            ((this.offers==null && other.getOffers()==null) || 
             (this.offers!=null &&
              java.util.Arrays.equals(this.offers, other.getOffers()))) &&
            ((this.restrictions==null && other.getRestrictions()==null) || 
             (this.restrictions!=null &&
              java.util.Arrays.equals(this.restrictions, other.getRestrictions()))) &&
            ((this.specialNotes==null && other.getSpecialNotes()==null) || 
             (this.specialNotes!=null &&
              java.util.Arrays.equals(this.specialNotes, other.getSpecialNotes()))) &&
            ((this.contractType==null && other.getContractType()==null) || 
             (this.contractType!=null &&
              this.contractType.equals(other.getContractType()))) &&
            this.comissionable == other.isComissionable() &&
            this.comissionPercent == other.getComissionPercent() &&
            this.comissionTaxPercent == other.getComissionTaxPercent() &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            this.recommendedPrices == other.isRecommendedPrices() &&
            ((this.bookingFrom==null && other.getBookingFrom()==null) || 
             (this.bookingFrom!=null &&
              this.bookingFrom.equals(other.getBookingFrom()))) &&
            ((this.bookingTo==null && other.getBookingTo()==null) || 
             (this.bookingTo!=null &&
              this.bookingTo.equals(other.getBookingTo()))) &&
            this.directPayment == other.isDirectPayment() &&
            this.extranetContract == other.isExtranetContract() &&
            ((this.applicationTypeOffer==null && other.getApplicationTypeOffer()==null) || 
             (this.applicationTypeOffer!=null &&
              this.applicationTypeOffer.equals(other.getApplicationTypeOffer())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getAges() != null) {
            _hashCode += getAges().hashCode();
        }
        if (getContractRestrictions() != null) {
            _hashCode += getContractRestrictions().hashCode();
        }
        if (getRates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCancellationPolicies() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCancellationPolicies());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCancellationPolicies(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOffers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOffers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOffers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRestrictions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRestrictions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRestrictions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSpecialNotes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSpecialNotes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSpecialNotes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getContractType() != null) {
            _hashCode += getContractType().hashCode();
        }
        _hashCode += (isComissionable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Double(getComissionPercent()).hashCode();
        _hashCode += new Double(getComissionTaxPercent()).hashCode();
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        _hashCode += (isRecommendedPrices() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getBookingFrom() != null) {
            _hashCode += getBookingFrom().hashCode();
        }
        if (getBookingTo() != null) {
            _hashCode += getBookingTo().hashCode();
        }
        _hashCode += (isDirectPayment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isExtranetContract() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getApplicationTypeOffer() != null) {
            _hashCode += getApplicationTypeOffer().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanContract.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanContract"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("contractType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ContractType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("comissionable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Comissionable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("comissionPercent");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ComissionPercent"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("comissionTaxPercent");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ComissionTaxPercent"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Currency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("recommendedPrices");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RecommendedPrices"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bookingFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BookingFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bookingTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BookingTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("directPayment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DirectPayment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("extranetContract");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ExtranetContract"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applicationTypeOffer");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplicationTypeOffer"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationTypeOffer"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contractRestrictions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContractRestrictions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractRestrictions"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanTax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Tax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicy"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanSupplement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplement"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("offers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Offers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanOffer"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Offer"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("restrictions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Restrictions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRestriction"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Restriction"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("specialNotes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SpecialNotes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelRatePlanSpecialNoteText"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Note"));
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
