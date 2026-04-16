/**
 * JP_InsuranceItem.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_InsuranceItem  extends es.juniper.www.webservice._2007.JP_BaseItem  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InsuranceInfo insuranceInfo;

    private es.juniper.www.webservice._2007.JP_RelPax[] relPaxes;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    public JP_InsuranceItem() {
    }

    public JP_InsuranceItem(
           java.lang.String itemId,
           es.juniper.www.webservice._2007.JP_ItemStatus status,
           es.juniper.www.webservice._2007.JP_ExternalInfo externalInfo,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_ModificationInfo modifications,
           java.util.Date start,
           java.util.Date end,
           es.juniper.www.webservice._2007.JP_InsuranceInfo insuranceInfo,
           es.juniper.www.webservice._2007.JP_RelPax[] relPaxes) {
        super(
            itemId,
            status,
            externalInfo,
            prices,
            cancellationPolicy,
            cancellationPolicyCost,
            comments,
            modifications);
        this.start = start;
        this.end = end;
        this.insuranceInfo = insuranceInfo;
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the insuranceInfo value for this JP_InsuranceItem.
     * 
     * @return insuranceInfo
     */
    public es.juniper.www.webservice._2007.JP_InsuranceInfo getInsuranceInfo() {
        return insuranceInfo;
    }


    /**
     * Sets the insuranceInfo value for this JP_InsuranceItem.
     * 
     * @param insuranceInfo
     */
    public void setInsuranceInfo(es.juniper.www.webservice._2007.JP_InsuranceInfo insuranceInfo) {
        this.insuranceInfo = insuranceInfo;
    }


    /**
     * Gets the relPaxes value for this JP_InsuranceItem.
     * 
     * @return relPaxes
     */
    public es.juniper.www.webservice._2007.JP_RelPax[] getRelPaxes() {
        return relPaxes;
    }


    /**
     * Sets the relPaxes value for this JP_InsuranceItem.
     * 
     * @param relPaxes
     */
    public void setRelPaxes(es.juniper.www.webservice._2007.JP_RelPax[] relPaxes) {
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the start value for this JP_InsuranceItem.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_InsuranceItem.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_InsuranceItem.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_InsuranceItem.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_InsuranceItem)) return false;
        JP_InsuranceItem other = (JP_InsuranceItem) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.insuranceInfo==null && other.getInsuranceInfo()==null) || 
             (this.insuranceInfo!=null &&
              this.insuranceInfo.equals(other.getInsuranceInfo()))) &&
            ((this.relPaxes==null && other.getRelPaxes()==null) || 
             (this.relPaxes!=null &&
              java.util.Arrays.equals(this.relPaxes, other.getRelPaxes()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd())));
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
        if (getInsuranceInfo() != null) {
            _hashCode += getInsuranceInfo().hashCode();
        }
        if (getRelPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_InsuranceItem.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceItem"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insuranceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax"));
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
