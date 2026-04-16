/**
 * JP_VisaItem.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaItem  extends es.juniper.www.webservice._2007.JP_BaseItem  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_VisaInfo visaInfo;

    private es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_VisaOption[] visaOptions;

    private es.juniper.www.webservice._2007.JP_RelPax[] relPaxes;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private java.lang.String code;  // attribute

    public JP_VisaItem() {
    }

    public JP_VisaItem(
           java.lang.String itemId,
           es.juniper.www.webservice._2007.JP_ItemStatus status,
           es.juniper.www.webservice._2007.JP_ExternalInfo externalInfo,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules _cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_ModificationInfo modifications,
           java.util.Date start,
           java.util.Date end,
           java.lang.String code,
           es.juniper.www.webservice._2007.JP_VisaInfo visaInfo,
           es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_VisaOption[] visaOptions,
           es.juniper.www.webservice._2007.JP_RelPax[] relPaxes) {
        super(
            itemId,
            status,
            externalInfo,
            prices,
            _cancellationPolicy,
            cancellationPolicyCost,
            comments,
            modifications);
        this.start = start;
        this.end = end;
        this.code = code;
        this.visaInfo = visaInfo;
        this.additionalElements = additionalElements;
        this.cancellationPolicy = cancellationPolicy;
        this.visaOptions = visaOptions;
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the visaInfo value for this JP_VisaItem.
     * 
     * @return visaInfo
     */
    public es.juniper.www.webservice._2007.JP_VisaInfo getVisaInfo() {
        return visaInfo;
    }


    /**
     * Sets the visaInfo value for this JP_VisaItem.
     * 
     * @param visaInfo
     */
    public void setVisaInfo(es.juniper.www.webservice._2007.JP_VisaInfo visaInfo) {
        this.visaInfo = visaInfo;
    }


    /**
     * Gets the additionalElements value for this JP_VisaItem.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_PackageAdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_VisaItem.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_PackageAdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the cancellationPolicy value for this JP_VisaItem.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_VisaItem.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the visaOptions value for this JP_VisaItem.
     * 
     * @return visaOptions
     */
    public es.juniper.www.webservice._2007.JP_VisaOption[] getVisaOptions() {
        return visaOptions;
    }


    /**
     * Sets the visaOptions value for this JP_VisaItem.
     * 
     * @param visaOptions
     */
    public void setVisaOptions(es.juniper.www.webservice._2007.JP_VisaOption[] visaOptions) {
        this.visaOptions = visaOptions;
    }


    /**
     * Gets the relPaxes value for this JP_VisaItem.
     * 
     * @return relPaxes
     */
    public es.juniper.www.webservice._2007.JP_RelPax[] getRelPaxes() {
        return relPaxes;
    }


    /**
     * Sets the relPaxes value for this JP_VisaItem.
     * 
     * @param relPaxes
     */
    public void setRelPaxes(es.juniper.www.webservice._2007.JP_RelPax[] relPaxes) {
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the start value for this JP_VisaItem.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_VisaItem.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_VisaItem.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_VisaItem.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the code value for this JP_VisaItem.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_VisaItem.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaItem)) return false;
        JP_VisaItem other = (JP_VisaItem) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.visaInfo==null && other.getVisaInfo()==null) || 
             (this.visaInfo!=null &&
              this.visaInfo.equals(other.getVisaInfo()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.visaOptions==null && other.getVisaOptions()==null) || 
             (this.visaOptions!=null &&
              java.util.Arrays.equals(this.visaOptions, other.getVisaOptions()))) &&
            ((this.relPaxes==null && other.getRelPaxes()==null) || 
             (this.relPaxes!=null &&
              java.util.Arrays.equals(this.relPaxes, other.getRelPaxes()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode())));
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
        if (getVisaInfo() != null) {
            _hashCode += getVisaInfo().hashCode();
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getVisaOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getVisaOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getVisaOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_VisaItem.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaItem"));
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
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaOption"));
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
