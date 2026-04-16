/**
 * JP_CruiseItem.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseItem  extends es.juniper.www.webservice._2007.JP_BaseItem  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseResult cruise;

    private es.juniper.www.webservice._2007.JP_AdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_ExtendedRelPaxDist[] relPaxesDist;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    public JP_CruiseItem() {
    }

    public JP_CruiseItem(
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
           es.juniper.www.webservice._2007.JP_CruiseResult cruise,
           es.juniper.www.webservice._2007.JP_AdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_ExtendedRelPaxDist[] relPaxesDist) {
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
        this.cruise = cruise;
        this.additionalElements = additionalElements;
        this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the cruise value for this JP_CruiseItem.
     * 
     * @return cruise
     */
    public es.juniper.www.webservice._2007.JP_CruiseResult getCruise() {
        return cruise;
    }


    /**
     * Sets the cruise value for this JP_CruiseItem.
     * 
     * @param cruise
     */
    public void setCruise(es.juniper.www.webservice._2007.JP_CruiseResult cruise) {
        this.cruise = cruise;
    }


    /**
     * Gets the additionalElements value for this JP_CruiseItem.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_AdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_CruiseItem.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_AdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the relPaxesDist value for this JP_CruiseItem.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_ExtendedRelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_CruiseItem.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_ExtendedRelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the start value for this JP_CruiseItem.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_CruiseItem.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_CruiseItem.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_CruiseItem.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseItem)) return false;
        JP_CruiseItem other = (JP_CruiseItem) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.cruise==null && other.getCruise()==null) || 
             (this.cruise!=null &&
              this.cruise.equals(other.getCruise()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.relPaxesDist==null && other.getRelPaxesDist()==null) || 
             (this.relPaxesDist!=null &&
              java.util.Arrays.equals(this.relPaxesDist, other.getRelPaxesDist()))) &&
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
        if (getCruise() != null) {
            _hashCode += getCruise().hashCode();
        }
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getRelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxesDist(), i);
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
        new org.apache.axis.description.TypeDesc(JP_CruiseItem.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItem"));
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
        elemField.setFieldName("cruise");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cruise"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist"));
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
