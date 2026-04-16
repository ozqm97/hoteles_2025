/**
 * JP_CustomerStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CustomerStaticData  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String reference;

    private java.lang.String companyName;

    private es.juniper.www.webservice._2007.JP_CustomerIDElement category;

    private es.juniper.www.webservice._2007.JP_GuideType guideType;

    private es.juniper.www.webservice._2007.JP_CustomerIDElement agencyGroup;

    private es.juniper.www.webservice._2007.JP_CustomerIDElement saleOrganization;

    private es.juniper.www.webservice._2007.JP_CustomerCodeElement[] salesChannels;

    private es.juniper.www.webservice._2007.JP_CustomerCodeElement paymentType;

    private es.juniper.www.webservice._2007.JP_CustomerIDElement[] paymentAccounts;

    private es.juniper.www.webservice._2007.JP_AlternateReceiptType[] alternateReceiptTypes;

    private es.juniper.www.webservice._2007.JP_CustomerIDElement[] referredClients;

    private es.juniper.www.webservice._2007.JP_CustomerIDElement[] departments;

    private int id;  // attribute

    private int clientTypeId;  // attribute

    private java.lang.String registrationDate;  // attribute

    private java.lang.String acceptationDate;  // attribute

    private java.lang.String activationDate;  // attribute

    private java.lang.String url;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    private java.lang.String intCode;  // attribute

    public JP_CustomerStaticData() {
    }

    public JP_CustomerStaticData(
           java.lang.String name,
           java.lang.String reference,
           java.lang.String companyName,
           es.juniper.www.webservice._2007.JP_CustomerIDElement category,
           es.juniper.www.webservice._2007.JP_GuideType guideType,
           es.juniper.www.webservice._2007.JP_CustomerIDElement agencyGroup,
           es.juniper.www.webservice._2007.JP_CustomerIDElement saleOrganization,
           es.juniper.www.webservice._2007.JP_CustomerCodeElement[] salesChannels,
           es.juniper.www.webservice._2007.JP_CustomerCodeElement paymentType,
           es.juniper.www.webservice._2007.JP_CustomerIDElement[] paymentAccounts,
           es.juniper.www.webservice._2007.JP_AlternateReceiptType[] alternateReceiptTypes,
           es.juniper.www.webservice._2007.JP_CustomerIDElement[] referredClients,
           es.juniper.www.webservice._2007.JP_CustomerIDElement[] departments,
           int id,
           int clientTypeId,
           java.lang.String registrationDate,
           java.lang.String acceptationDate,
           java.lang.String activationDate,
           java.lang.String url,
           java.util.Calendar timeStamp,
           java.lang.String intCode) {
           this.name = name;
           this.reference = reference;
           this.companyName = companyName;
           this.category = category;
           this.guideType = guideType;
           this.agencyGroup = agencyGroup;
           this.saleOrganization = saleOrganization;
           this.salesChannels = salesChannels;
           this.paymentType = paymentType;
           this.paymentAccounts = paymentAccounts;
           this.alternateReceiptTypes = alternateReceiptTypes;
           this.referredClients = referredClients;
           this.departments = departments;
           this.id = id;
           this.clientTypeId = clientTypeId;
           this.registrationDate = registrationDate;
           this.acceptationDate = acceptationDate;
           this.activationDate = activationDate;
           this.url = url;
           this.timeStamp = timeStamp;
           this.intCode = intCode;
    }


    /**
     * Gets the name value for this JP_CustomerStaticData.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CustomerStaticData.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the reference value for this JP_CustomerStaticData.
     * 
     * @return reference
     */
    public java.lang.String getReference() {
        return reference;
    }


    /**
     * Sets the reference value for this JP_CustomerStaticData.
     * 
     * @param reference
     */
    public void setReference(java.lang.String reference) {
        this.reference = reference;
    }


    /**
     * Gets the companyName value for this JP_CustomerStaticData.
     * 
     * @return companyName
     */
    public java.lang.String getCompanyName() {
        return companyName;
    }


    /**
     * Sets the companyName value for this JP_CustomerStaticData.
     * 
     * @param companyName
     */
    public void setCompanyName(java.lang.String companyName) {
        this.companyName = companyName;
    }


    /**
     * Gets the category value for this JP_CustomerStaticData.
     * 
     * @return category
     */
    public es.juniper.www.webservice._2007.JP_CustomerIDElement getCategory() {
        return category;
    }


    /**
     * Sets the category value for this JP_CustomerStaticData.
     * 
     * @param category
     */
    public void setCategory(es.juniper.www.webservice._2007.JP_CustomerIDElement category) {
        this.category = category;
    }


    /**
     * Gets the guideType value for this JP_CustomerStaticData.
     * 
     * @return guideType
     */
    public es.juniper.www.webservice._2007.JP_GuideType getGuideType() {
        return guideType;
    }


    /**
     * Sets the guideType value for this JP_CustomerStaticData.
     * 
     * @param guideType
     */
    public void setGuideType(es.juniper.www.webservice._2007.JP_GuideType guideType) {
        this.guideType = guideType;
    }


    /**
     * Gets the agencyGroup value for this JP_CustomerStaticData.
     * 
     * @return agencyGroup
     */
    public es.juniper.www.webservice._2007.JP_CustomerIDElement getAgencyGroup() {
        return agencyGroup;
    }


    /**
     * Sets the agencyGroup value for this JP_CustomerStaticData.
     * 
     * @param agencyGroup
     */
    public void setAgencyGroup(es.juniper.www.webservice._2007.JP_CustomerIDElement agencyGroup) {
        this.agencyGroup = agencyGroup;
    }


    /**
     * Gets the saleOrganization value for this JP_CustomerStaticData.
     * 
     * @return saleOrganization
     */
    public es.juniper.www.webservice._2007.JP_CustomerIDElement getSaleOrganization() {
        return saleOrganization;
    }


    /**
     * Sets the saleOrganization value for this JP_CustomerStaticData.
     * 
     * @param saleOrganization
     */
    public void setSaleOrganization(es.juniper.www.webservice._2007.JP_CustomerIDElement saleOrganization) {
        this.saleOrganization = saleOrganization;
    }


    /**
     * Gets the salesChannels value for this JP_CustomerStaticData.
     * 
     * @return salesChannels
     */
    public es.juniper.www.webservice._2007.JP_CustomerCodeElement[] getSalesChannels() {
        return salesChannels;
    }


    /**
     * Sets the salesChannels value for this JP_CustomerStaticData.
     * 
     * @param salesChannels
     */
    public void setSalesChannels(es.juniper.www.webservice._2007.JP_CustomerCodeElement[] salesChannels) {
        this.salesChannels = salesChannels;
    }


    /**
     * Gets the paymentType value for this JP_CustomerStaticData.
     * 
     * @return paymentType
     */
    public es.juniper.www.webservice._2007.JP_CustomerCodeElement getPaymentType() {
        return paymentType;
    }


    /**
     * Sets the paymentType value for this JP_CustomerStaticData.
     * 
     * @param paymentType
     */
    public void setPaymentType(es.juniper.www.webservice._2007.JP_CustomerCodeElement paymentType) {
        this.paymentType = paymentType;
    }


    /**
     * Gets the paymentAccounts value for this JP_CustomerStaticData.
     * 
     * @return paymentAccounts
     */
    public es.juniper.www.webservice._2007.JP_CustomerIDElement[] getPaymentAccounts() {
        return paymentAccounts;
    }


    /**
     * Sets the paymentAccounts value for this JP_CustomerStaticData.
     * 
     * @param paymentAccounts
     */
    public void setPaymentAccounts(es.juniper.www.webservice._2007.JP_CustomerIDElement[] paymentAccounts) {
        this.paymentAccounts = paymentAccounts;
    }


    /**
     * Gets the alternateReceiptTypes value for this JP_CustomerStaticData.
     * 
     * @return alternateReceiptTypes
     */
    public es.juniper.www.webservice._2007.JP_AlternateReceiptType[] getAlternateReceiptTypes() {
        return alternateReceiptTypes;
    }


    /**
     * Sets the alternateReceiptTypes value for this JP_CustomerStaticData.
     * 
     * @param alternateReceiptTypes
     */
    public void setAlternateReceiptTypes(es.juniper.www.webservice._2007.JP_AlternateReceiptType[] alternateReceiptTypes) {
        this.alternateReceiptTypes = alternateReceiptTypes;
    }


    /**
     * Gets the referredClients value for this JP_CustomerStaticData.
     * 
     * @return referredClients
     */
    public es.juniper.www.webservice._2007.JP_CustomerIDElement[] getReferredClients() {
        return referredClients;
    }


    /**
     * Sets the referredClients value for this JP_CustomerStaticData.
     * 
     * @param referredClients
     */
    public void setReferredClients(es.juniper.www.webservice._2007.JP_CustomerIDElement[] referredClients) {
        this.referredClients = referredClients;
    }


    /**
     * Gets the departments value for this JP_CustomerStaticData.
     * 
     * @return departments
     */
    public es.juniper.www.webservice._2007.JP_CustomerIDElement[] getDepartments() {
        return departments;
    }


    /**
     * Sets the departments value for this JP_CustomerStaticData.
     * 
     * @param departments
     */
    public void setDepartments(es.juniper.www.webservice._2007.JP_CustomerIDElement[] departments) {
        this.departments = departments;
    }


    /**
     * Gets the id value for this JP_CustomerStaticData.
     * 
     * @return id
     */
    public int getId() {
        return id;
    }


    /**
     * Sets the id value for this JP_CustomerStaticData.
     * 
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }


    /**
     * Gets the clientTypeId value for this JP_CustomerStaticData.
     * 
     * @return clientTypeId
     */
    public int getClientTypeId() {
        return clientTypeId;
    }


    /**
     * Sets the clientTypeId value for this JP_CustomerStaticData.
     * 
     * @param clientTypeId
     */
    public void setClientTypeId(int clientTypeId) {
        this.clientTypeId = clientTypeId;
    }


    /**
     * Gets the registrationDate value for this JP_CustomerStaticData.
     * 
     * @return registrationDate
     */
    public java.lang.String getRegistrationDate() {
        return registrationDate;
    }


    /**
     * Sets the registrationDate value for this JP_CustomerStaticData.
     * 
     * @param registrationDate
     */
    public void setRegistrationDate(java.lang.String registrationDate) {
        this.registrationDate = registrationDate;
    }


    /**
     * Gets the acceptationDate value for this JP_CustomerStaticData.
     * 
     * @return acceptationDate
     */
    public java.lang.String getAcceptationDate() {
        return acceptationDate;
    }


    /**
     * Sets the acceptationDate value for this JP_CustomerStaticData.
     * 
     * @param acceptationDate
     */
    public void setAcceptationDate(java.lang.String acceptationDate) {
        this.acceptationDate = acceptationDate;
    }


    /**
     * Gets the activationDate value for this JP_CustomerStaticData.
     * 
     * @return activationDate
     */
    public java.lang.String getActivationDate() {
        return activationDate;
    }


    /**
     * Sets the activationDate value for this JP_CustomerStaticData.
     * 
     * @param activationDate
     */
    public void setActivationDate(java.lang.String activationDate) {
        this.activationDate = activationDate;
    }


    /**
     * Gets the url value for this JP_CustomerStaticData.
     * 
     * @return url
     */
    public java.lang.String getUrl() {
        return url;
    }


    /**
     * Sets the url value for this JP_CustomerStaticData.
     * 
     * @param url
     */
    public void setUrl(java.lang.String url) {
        this.url = url;
    }


    /**
     * Gets the timeStamp value for this JP_CustomerStaticData.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_CustomerStaticData.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }


    /**
     * Gets the intCode value for this JP_CustomerStaticData.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_CustomerStaticData.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CustomerStaticData)) return false;
        JP_CustomerStaticData other = (JP_CustomerStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.reference==null && other.getReference()==null) || 
             (this.reference!=null &&
              this.reference.equals(other.getReference()))) &&
            ((this.companyName==null && other.getCompanyName()==null) || 
             (this.companyName!=null &&
              this.companyName.equals(other.getCompanyName()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.guideType==null && other.getGuideType()==null) || 
             (this.guideType!=null &&
              this.guideType.equals(other.getGuideType()))) &&
            ((this.agencyGroup==null && other.getAgencyGroup()==null) || 
             (this.agencyGroup!=null &&
              this.agencyGroup.equals(other.getAgencyGroup()))) &&
            ((this.saleOrganization==null && other.getSaleOrganization()==null) || 
             (this.saleOrganization!=null &&
              this.saleOrganization.equals(other.getSaleOrganization()))) &&
            ((this.salesChannels==null && other.getSalesChannels()==null) || 
             (this.salesChannels!=null &&
              java.util.Arrays.equals(this.salesChannels, other.getSalesChannels()))) &&
            ((this.paymentType==null && other.getPaymentType()==null) || 
             (this.paymentType!=null &&
              this.paymentType.equals(other.getPaymentType()))) &&
            ((this.paymentAccounts==null && other.getPaymentAccounts()==null) || 
             (this.paymentAccounts!=null &&
              java.util.Arrays.equals(this.paymentAccounts, other.getPaymentAccounts()))) &&
            ((this.alternateReceiptTypes==null && other.getAlternateReceiptTypes()==null) || 
             (this.alternateReceiptTypes!=null &&
              java.util.Arrays.equals(this.alternateReceiptTypes, other.getAlternateReceiptTypes()))) &&
            ((this.referredClients==null && other.getReferredClients()==null) || 
             (this.referredClients!=null &&
              java.util.Arrays.equals(this.referredClients, other.getReferredClients()))) &&
            ((this.departments==null && other.getDepartments()==null) || 
             (this.departments!=null &&
              java.util.Arrays.equals(this.departments, other.getDepartments()))) &&
            this.id == other.getId() &&
            this.clientTypeId == other.getClientTypeId() &&
            ((this.registrationDate==null && other.getRegistrationDate()==null) || 
             (this.registrationDate!=null &&
              this.registrationDate.equals(other.getRegistrationDate()))) &&
            ((this.acceptationDate==null && other.getAcceptationDate()==null) || 
             (this.acceptationDate!=null &&
              this.acceptationDate.equals(other.getAcceptationDate()))) &&
            ((this.activationDate==null && other.getActivationDate()==null) || 
             (this.activationDate!=null &&
              this.activationDate.equals(other.getActivationDate()))) &&
            ((this.url==null && other.getUrl()==null) || 
             (this.url!=null &&
              this.url.equals(other.getUrl()))) &&
            ((this.timeStamp==null && other.getTimeStamp()==null) || 
             (this.timeStamp!=null &&
              this.timeStamp.equals(other.getTimeStamp()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getReference() != null) {
            _hashCode += getReference().hashCode();
        }
        if (getCompanyName() != null) {
            _hashCode += getCompanyName().hashCode();
        }
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        if (getGuideType() != null) {
            _hashCode += getGuideType().hashCode();
        }
        if (getAgencyGroup() != null) {
            _hashCode += getAgencyGroup().hashCode();
        }
        if (getSaleOrganization() != null) {
            _hashCode += getSaleOrganization().hashCode();
        }
        if (getSalesChannels() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSalesChannels());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSalesChannels(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPaymentType() != null) {
            _hashCode += getPaymentType().hashCode();
        }
        if (getPaymentAccounts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaymentAccounts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaymentAccounts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAlternateReceiptTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAlternateReceiptTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAlternateReceiptTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getReferredClients() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReferredClients());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReferredClients(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDepartments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDepartments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDepartments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getId();
        _hashCode += getClientTypeId();
        if (getRegistrationDate() != null) {
            _hashCode += getRegistrationDate().hashCode();
        }
        if (getAcceptationDate() != null) {
            _hashCode += getAcceptationDate().hashCode();
        }
        if (getActivationDate() != null) {
            _hashCode += getActivationDate().hashCode();
        }
        if (getUrl() != null) {
            _hashCode += getUrl().hashCode();
        }
        if (getTimeStamp() != null) {
            _hashCode += getTimeStamp().hashCode();
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CustomerStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerStaticData"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("clientTypeId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ClientTypeId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("registrationDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RegistrationDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("acceptationDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AcceptationDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("activationDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ActivationDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("url");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Url"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeStamp");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeStamp"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("companyName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CompanyName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("category");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Category"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("guideType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GuideType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GuideType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyGroup"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("saleOrganization");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SaleOrganization"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("salesChannels");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SalesChannels"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerCodeElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Channel"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paymentType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerCodeElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paymentAccounts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentAccounts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Account"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("alternateReceiptTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AlternateReceiptTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AlternateReceiptType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AlternateReceiptType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("referredClients");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReferredClients"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReferredClient"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Departments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Department"));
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
