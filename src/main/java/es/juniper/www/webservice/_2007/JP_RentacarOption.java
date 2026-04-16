/**
 * JP_RentacarOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarOption  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_RentacarSaleContract contractInfo;

    private es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements;

    private java.lang.String pickUpCode;  // attribute

    private java.lang.String dropOffCode;  // attribute

    private java.lang.String acrissCode;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private boolean paymentOffice;  // attribute

    public JP_RentacarOption() {
    }

    public JP_RentacarOption(
           es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_RentacarSaleContract contractInfo,
           es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements,
           java.lang.String pickUpCode,
           java.lang.String dropOffCode,
           java.lang.String acrissCode,
           java.lang.String ratePlanCode,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           boolean paymentOffice) {
           this.rentacarInfo = rentacarInfo;
           this.prices = prices;
           this.contractInfo = contractInfo;
           this.additionalElements = additionalElements;
           this.pickUpCode = pickUpCode;
           this.dropOffCode = dropOffCode;
           this.acrissCode = acrissCode;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
           this.paymentOffice = paymentOffice;
    }


    /**
     * Gets the rentacarInfo value for this JP_RentacarOption.
     * 
     * @return rentacarInfo
     */
    public es.juniper.www.webservice._2007.JP_RentacarInfo getRentacarInfo() {
        return rentacarInfo;
    }


    /**
     * Sets the rentacarInfo value for this JP_RentacarOption.
     * 
     * @param rentacarInfo
     */
    public void setRentacarInfo(es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo) {
        this.rentacarInfo = rentacarInfo;
    }


    /**
     * Gets the prices value for this JP_RentacarOption.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_RentacarOption.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the contractInfo value for this JP_RentacarOption.
     * 
     * @return contractInfo
     */
    public es.juniper.www.webservice._2007.JP_RentacarSaleContract getContractInfo() {
        return contractInfo;
    }


    /**
     * Sets the contractInfo value for this JP_RentacarOption.
     * 
     * @param contractInfo
     */
    public void setContractInfo(es.juniper.www.webservice._2007.JP_RentacarSaleContract contractInfo) {
        this.contractInfo = contractInfo;
    }


    /**
     * Gets the additionalElements value for this JP_RentacarOption.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_RentacarAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_RentacarOption.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the pickUpCode value for this JP_RentacarOption.
     * 
     * @return pickUpCode
     */
    public java.lang.String getPickUpCode() {
        return pickUpCode;
    }


    /**
     * Sets the pickUpCode value for this JP_RentacarOption.
     * 
     * @param pickUpCode
     */
    public void setPickUpCode(java.lang.String pickUpCode) {
        this.pickUpCode = pickUpCode;
    }


    /**
     * Gets the dropOffCode value for this JP_RentacarOption.
     * 
     * @return dropOffCode
     */
    public java.lang.String getDropOffCode() {
        return dropOffCode;
    }


    /**
     * Sets the dropOffCode value for this JP_RentacarOption.
     * 
     * @param dropOffCode
     */
    public void setDropOffCode(java.lang.String dropOffCode) {
        this.dropOffCode = dropOffCode;
    }


    /**
     * Gets the acrissCode value for this JP_RentacarOption.
     * 
     * @return acrissCode
     */
    public java.lang.String getAcrissCode() {
        return acrissCode;
    }


    /**
     * Sets the acrissCode value for this JP_RentacarOption.
     * 
     * @param acrissCode
     */
    public void setAcrissCode(java.lang.String acrissCode) {
        this.acrissCode = acrissCode;
    }


    /**
     * Gets the ratePlanCode value for this JP_RentacarOption.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_RentacarOption.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_RentacarOption.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_RentacarOption.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the paymentOffice value for this JP_RentacarOption.
     * 
     * @return paymentOffice
     */
    public boolean isPaymentOffice() {
        return paymentOffice;
    }


    /**
     * Sets the paymentOffice value for this JP_RentacarOption.
     * 
     * @param paymentOffice
     */
    public void setPaymentOffice(boolean paymentOffice) {
        this.paymentOffice = paymentOffice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarOption)) return false;
        JP_RentacarOption other = (JP_RentacarOption) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarInfo==null && other.getRentacarInfo()==null) || 
             (this.rentacarInfo!=null &&
              this.rentacarInfo.equals(other.getRentacarInfo()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.contractInfo==null && other.getContractInfo()==null) || 
             (this.contractInfo!=null &&
              this.contractInfo.equals(other.getContractInfo()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.pickUpCode==null && other.getPickUpCode()==null) || 
             (this.pickUpCode!=null &&
              this.pickUpCode.equals(other.getPickUpCode()))) &&
            ((this.dropOffCode==null && other.getDropOffCode()==null) || 
             (this.dropOffCode!=null &&
              this.dropOffCode.equals(other.getDropOffCode()))) &&
            ((this.acrissCode==null && other.getAcrissCode()==null) || 
             (this.acrissCode!=null &&
              this.acrissCode.equals(other.getAcrissCode()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.paymentOffice == other.isPaymentOffice();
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
        if (getRentacarInfo() != null) {
            _hashCode += getRentacarInfo().hashCode();
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getContractInfo() != null) {
            _hashCode += getContractInfo().hashCode();
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getPickUpCode() != null) {
            _hashCode += getPickUpCode().hashCode();
        }
        if (getDropOffCode() != null) {
            _hashCode += getDropOffCode().hashCode();
        }
        if (getAcrissCode() != null) {
            _hashCode += getAcrissCode().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += (isPaymentOffice() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarOption"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pickUpCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PickUpCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dropOffCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DropOffCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("acrissCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AcrissCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentOffice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentOffice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contractInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContractInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarSaleContract"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
