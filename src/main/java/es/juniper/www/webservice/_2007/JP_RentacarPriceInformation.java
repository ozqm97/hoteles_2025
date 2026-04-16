/**
 * JP_RentacarPriceInformation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarPriceInformation  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private java.lang.String saleContractName;

    private java.lang.String costContractName;

    private es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements;

    public JP_RentacarPriceInformation() {
    }

    public JP_RentacarPriceInformation(
           es.juniper.www.webservice._2007.JP_Price[] prices,
           java.lang.String saleContractName,
           java.lang.String costContractName,
           es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements) {
           this.prices = prices;
           this.saleContractName = saleContractName;
           this.costContractName = costContractName;
           this.additionalElements = additionalElements;
    }


    /**
     * Gets the prices value for this JP_RentacarPriceInformation.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_RentacarPriceInformation.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the saleContractName value for this JP_RentacarPriceInformation.
     * 
     * @return saleContractName
     */
    public java.lang.String getSaleContractName() {
        return saleContractName;
    }


    /**
     * Sets the saleContractName value for this JP_RentacarPriceInformation.
     * 
     * @param saleContractName
     */
    public void setSaleContractName(java.lang.String saleContractName) {
        this.saleContractName = saleContractName;
    }


    /**
     * Gets the costContractName value for this JP_RentacarPriceInformation.
     * 
     * @return costContractName
     */
    public java.lang.String getCostContractName() {
        return costContractName;
    }


    /**
     * Sets the costContractName value for this JP_RentacarPriceInformation.
     * 
     * @param costContractName
     */
    public void setCostContractName(java.lang.String costContractName) {
        this.costContractName = costContractName;
    }


    /**
     * Gets the additionalElements value for this JP_RentacarPriceInformation.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_RentacarAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_RentacarPriceInformation.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_RentacarAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarPriceInformation)) return false;
        JP_RentacarPriceInformation other = (JP_RentacarPriceInformation) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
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
              this.additionalElements.equals(other.getAdditionalElements())));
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarPriceInformation.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarPriceInformation"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
