/**
 * JP_RentacarCheckAvailOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarCheckAvailOption  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private java.lang.String saleContractName;

    private java.lang.String costContractName;

    private es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements;

    private java.lang.String pickUpCode;  // attribute

    private java.lang.String dropOffCode;  // attribute

    private java.lang.String acrissCode;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    public JP_RentacarCheckAvailOption() {
    }

    public JP_RentacarCheckAvailOption(
           es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           java.lang.String saleContractName,
           java.lang.String costContractName,
           es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements,
           java.lang.String pickUpCode,
           java.lang.String dropOffCode,
           java.lang.String acrissCode,
           java.lang.String ratePlanCode,
           es.juniper.www.webservice._2007.JP_AvailStatus status) {
           this.rentacarInfo = rentacarInfo;
           this.prices = prices;
           this.saleContractName = saleContractName;
           this.costContractName = costContractName;
           this.additionalElements = additionalElements;
           this.pickUpCode = pickUpCode;
           this.dropOffCode = dropOffCode;
           this.acrissCode = acrissCode;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
    }


    /**
     * Gets the rentacarInfo value for this JP_RentacarCheckAvailOption.
     * 
     * @return rentacarInfo
     */
    public es.juniper.www.webservice._2007.JP_RentacarInfo getRentacarInfo() {
        return rentacarInfo;
    }


    /**
     * Sets the rentacarInfo value for this JP_RentacarCheckAvailOption.
     * 
     * @param rentacarInfo
     */
    public void setRentacarInfo(es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo) {
        this.rentacarInfo = rentacarInfo;
    }


    /**
     * Gets the prices value for this JP_RentacarCheckAvailOption.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_RentacarCheckAvailOption.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the saleContractName value for this JP_RentacarCheckAvailOption.
     * 
     * @return saleContractName
     */
    public java.lang.String getSaleContractName() {
        return saleContractName;
    }


    /**
     * Sets the saleContractName value for this JP_RentacarCheckAvailOption.
     * 
     * @param saleContractName
     */
    public void setSaleContractName(java.lang.String saleContractName) {
        this.saleContractName = saleContractName;
    }


    /**
     * Gets the costContractName value for this JP_RentacarCheckAvailOption.
     * 
     * @return costContractName
     */
    public java.lang.String getCostContractName() {
        return costContractName;
    }


    /**
     * Sets the costContractName value for this JP_RentacarCheckAvailOption.
     * 
     * @param costContractName
     */
    public void setCostContractName(java.lang.String costContractName) {
        this.costContractName = costContractName;
    }


    /**
     * Gets the additionalElements value for this JP_RentacarCheckAvailOption.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_RentacarAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_RentacarCheckAvailOption.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the pickUpCode value for this JP_RentacarCheckAvailOption.
     * 
     * @return pickUpCode
     */
    public java.lang.String getPickUpCode() {
        return pickUpCode;
    }


    /**
     * Sets the pickUpCode value for this JP_RentacarCheckAvailOption.
     * 
     * @param pickUpCode
     */
    public void setPickUpCode(java.lang.String pickUpCode) {
        this.pickUpCode = pickUpCode;
    }


    /**
     * Gets the dropOffCode value for this JP_RentacarCheckAvailOption.
     * 
     * @return dropOffCode
     */
    public java.lang.String getDropOffCode() {
        return dropOffCode;
    }


    /**
     * Sets the dropOffCode value for this JP_RentacarCheckAvailOption.
     * 
     * @param dropOffCode
     */
    public void setDropOffCode(java.lang.String dropOffCode) {
        this.dropOffCode = dropOffCode;
    }


    /**
     * Gets the acrissCode value for this JP_RentacarCheckAvailOption.
     * 
     * @return acrissCode
     */
    public java.lang.String getAcrissCode() {
        return acrissCode;
    }


    /**
     * Sets the acrissCode value for this JP_RentacarCheckAvailOption.
     * 
     * @param acrissCode
     */
    public void setAcrissCode(java.lang.String acrissCode) {
        this.acrissCode = acrissCode;
    }


    /**
     * Gets the ratePlanCode value for this JP_RentacarCheckAvailOption.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_RentacarCheckAvailOption.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_RentacarCheckAvailOption.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_RentacarCheckAvailOption.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarCheckAvailOption)) return false;
        JP_RentacarCheckAvailOption other = (JP_RentacarCheckAvailOption) obj;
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
            ((this.saleContractName==null && other.getSaleContractName()==null) || 
             (this.saleContractName!=null &&
              this.saleContractName.equals(other.getSaleContractName()))) &&
            ((this.costContractName==null && other.getCostContractName()==null) || 
             (this.costContractName!=null &&
              this.costContractName.equals(other.getCostContractName()))) &&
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
              this.status.equals(other.getStatus())));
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
        if (getSaleContractName() != null) {
            _hashCode += getSaleContractName().hashCode();
        }
        if (getCostContractName() != null) {
            _hashCode += getCostContractName().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarCheckAvailOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailOption"));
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
        elemField.setFieldName("saleContractName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SaleContractName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("costContractName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CostContractName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
