/**
 * JP_TotalFixAmounts.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TotalFixAmounts  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Service service;

    private es.juniper.www.webservice._2007.JP_ServiceTaxes serviceTaxes;

    private es.juniper.www.webservice._2007.JP_Commissions commissions;

    private es.juniper.www.webservice._2007.JP_HandlingFees handlingFees;

    private es.juniper.www.webservice._2007.JP_Discount discount;

    private double recommended;  // attribute

    private double gross;  // attribute

    private double nett;  // attribute

    public JP_TotalFixAmounts() {
    }

    public JP_TotalFixAmounts(
           es.juniper.www.webservice._2007.JP_Service service,
           es.juniper.www.webservice._2007.JP_ServiceTaxes serviceTaxes,
           es.juniper.www.webservice._2007.JP_Commissions commissions,
           es.juniper.www.webservice._2007.JP_HandlingFees handlingFees,
           es.juniper.www.webservice._2007.JP_Discount discount,
           double recommended,
           double gross,
           double nett) {
           this.service = service;
           this.serviceTaxes = serviceTaxes;
           this.commissions = commissions;
           this.handlingFees = handlingFees;
           this.discount = discount;
           this.recommended = recommended;
           this.gross = gross;
           this.nett = nett;
    }


    /**
     * Gets the service value for this JP_TotalFixAmounts.
     * 
     * @return service
     */
    public es.juniper.www.webservice._2007.JP_Service getService() {
        return service;
    }


    /**
     * Sets the service value for this JP_TotalFixAmounts.
     * 
     * @param service
     */
    public void setService(es.juniper.www.webservice._2007.JP_Service service) {
        this.service = service;
    }


    /**
     * Gets the serviceTaxes value for this JP_TotalFixAmounts.
     * 
     * @return serviceTaxes
     */
    public es.juniper.www.webservice._2007.JP_ServiceTaxes getServiceTaxes() {
        return serviceTaxes;
    }


    /**
     * Sets the serviceTaxes value for this JP_TotalFixAmounts.
     * 
     * @param serviceTaxes
     */
    public void setServiceTaxes(es.juniper.www.webservice._2007.JP_ServiceTaxes serviceTaxes) {
        this.serviceTaxes = serviceTaxes;
    }


    /**
     * Gets the commissions value for this JP_TotalFixAmounts.
     * 
     * @return commissions
     */
    public es.juniper.www.webservice._2007.JP_Commissions getCommissions() {
        return commissions;
    }


    /**
     * Sets the commissions value for this JP_TotalFixAmounts.
     * 
     * @param commissions
     */
    public void setCommissions(es.juniper.www.webservice._2007.JP_Commissions commissions) {
        this.commissions = commissions;
    }


    /**
     * Gets the handlingFees value for this JP_TotalFixAmounts.
     * 
     * @return handlingFees
     */
    public es.juniper.www.webservice._2007.JP_HandlingFees getHandlingFees() {
        return handlingFees;
    }


    /**
     * Sets the handlingFees value for this JP_TotalFixAmounts.
     * 
     * @param handlingFees
     */
    public void setHandlingFees(es.juniper.www.webservice._2007.JP_HandlingFees handlingFees) {
        this.handlingFees = handlingFees;
    }


    /**
     * Gets the discount value for this JP_TotalFixAmounts.
     * 
     * @return discount
     */
    public es.juniper.www.webservice._2007.JP_Discount getDiscount() {
        return discount;
    }


    /**
     * Sets the discount value for this JP_TotalFixAmounts.
     * 
     * @param discount
     */
    public void setDiscount(es.juniper.www.webservice._2007.JP_Discount discount) {
        this.discount = discount;
    }


    /**
     * Gets the recommended value for this JP_TotalFixAmounts.
     * 
     * @return recommended
     */
    public double getRecommended() {
        return recommended;
    }


    /**
     * Sets the recommended value for this JP_TotalFixAmounts.
     * 
     * @param recommended
     */
    public void setRecommended(double recommended) {
        this.recommended = recommended;
    }


    /**
     * Gets the gross value for this JP_TotalFixAmounts.
     * 
     * @return gross
     */
    public double getGross() {
        return gross;
    }


    /**
     * Sets the gross value for this JP_TotalFixAmounts.
     * 
     * @param gross
     */
    public void setGross(double gross) {
        this.gross = gross;
    }


    /**
     * Gets the nett value for this JP_TotalFixAmounts.
     * 
     * @return nett
     */
    public double getNett() {
        return nett;
    }


    /**
     * Sets the nett value for this JP_TotalFixAmounts.
     * 
     * @param nett
     */
    public void setNett(double nett) {
        this.nett = nett;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TotalFixAmounts)) return false;
        JP_TotalFixAmounts other = (JP_TotalFixAmounts) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.service==null && other.getService()==null) || 
             (this.service!=null &&
              this.service.equals(other.getService()))) &&
            ((this.serviceTaxes==null && other.getServiceTaxes()==null) || 
             (this.serviceTaxes!=null &&
              this.serviceTaxes.equals(other.getServiceTaxes()))) &&
            ((this.commissions==null && other.getCommissions()==null) || 
             (this.commissions!=null &&
              this.commissions.equals(other.getCommissions()))) &&
            ((this.handlingFees==null && other.getHandlingFees()==null) || 
             (this.handlingFees!=null &&
              this.handlingFees.equals(other.getHandlingFees()))) &&
            ((this.discount==null && other.getDiscount()==null) || 
             (this.discount!=null &&
              this.discount.equals(other.getDiscount()))) &&
            this.recommended == other.getRecommended() &&
            this.gross == other.getGross() &&
            this.nett == other.getNett();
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
        if (getService() != null) {
            _hashCode += getService().hashCode();
        }
        if (getServiceTaxes() != null) {
            _hashCode += getServiceTaxes().hashCode();
        }
        if (getCommissions() != null) {
            _hashCode += getCommissions().hashCode();
        }
        if (getHandlingFees() != null) {
            _hashCode += getHandlingFees().hashCode();
        }
        if (getDiscount() != null) {
            _hashCode += getDiscount().hashCode();
        }
        _hashCode += new Double(getRecommended()).hashCode();
        _hashCode += new Double(getGross()).hashCode();
        _hashCode += new Double(getNett()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TotalFixAmounts.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TotalFixAmounts"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("recommended");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Recommended"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("gross");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Gross"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nett");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Nett"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("service");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Service"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Service"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceTaxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceTaxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceTaxes"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commissions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Commissions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Commissions"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("handlingFees");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HandlingFees"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HandlingFees"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("discount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Discount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Discount"));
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
