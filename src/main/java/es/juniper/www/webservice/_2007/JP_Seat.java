/**
 * JP_Seat.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Seat  implements java.io.Serializable {
    private java.lang.String[] situations;

    private java.lang.String avail;  // attribute

    private java.lang.String code;  // attribute

    private int group;  // attribute

    private boolean premium;  // attribute

    private java.lang.String seatSelectionCode;  // attribute

    public JP_Seat() {
    }

    public JP_Seat(
           java.lang.String[] situations,
           java.lang.String avail,
           java.lang.String code,
           int group,
           boolean premium,
           java.lang.String seatSelectionCode) {
           this.situations = situations;
           this.avail = avail;
           this.code = code;
           this.group = group;
           this.premium = premium;
           this.seatSelectionCode = seatSelectionCode;
    }


    /**
     * Gets the situations value for this JP_Seat.
     * 
     * @return situations
     */
    public java.lang.String[] getSituations() {
        return situations;
    }


    /**
     * Sets the situations value for this JP_Seat.
     * 
     * @param situations
     */
    public void setSituations(java.lang.String[] situations) {
        this.situations = situations;
    }


    /**
     * Gets the avail value for this JP_Seat.
     * 
     * @return avail
     */
    public java.lang.String getAvail() {
        return avail;
    }


    /**
     * Sets the avail value for this JP_Seat.
     * 
     * @param avail
     */
    public void setAvail(java.lang.String avail) {
        this.avail = avail;
    }


    /**
     * Gets the code value for this JP_Seat.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Seat.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the group value for this JP_Seat.
     * 
     * @return group
     */
    public int getGroup() {
        return group;
    }


    /**
     * Sets the group value for this JP_Seat.
     * 
     * @param group
     */
    public void setGroup(int group) {
        this.group = group;
    }


    /**
     * Gets the premium value for this JP_Seat.
     * 
     * @return premium
     */
    public boolean isPremium() {
        return premium;
    }


    /**
     * Sets the premium value for this JP_Seat.
     * 
     * @param premium
     */
    public void setPremium(boolean premium) {
        this.premium = premium;
    }


    /**
     * Gets the seatSelectionCode value for this JP_Seat.
     * 
     * @return seatSelectionCode
     */
    public java.lang.String getSeatSelectionCode() {
        return seatSelectionCode;
    }


    /**
     * Sets the seatSelectionCode value for this JP_Seat.
     * 
     * @param seatSelectionCode
     */
    public void setSeatSelectionCode(java.lang.String seatSelectionCode) {
        this.seatSelectionCode = seatSelectionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Seat)) return false;
        JP_Seat other = (JP_Seat) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.situations==null && other.getSituations()==null) || 
             (this.situations!=null &&
              java.util.Arrays.equals(this.situations, other.getSituations()))) &&
            ((this.avail==null && other.getAvail()==null) || 
             (this.avail!=null &&
              this.avail.equals(other.getAvail()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            this.group == other.getGroup() &&
            this.premium == other.isPremium() &&
            ((this.seatSelectionCode==null && other.getSeatSelectionCode()==null) || 
             (this.seatSelectionCode!=null &&
              this.seatSelectionCode.equals(other.getSeatSelectionCode())));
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
        if (getSituations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSituations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSituations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAvail() != null) {
            _hashCode += getAvail().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        _hashCode += getGroup();
        _hashCode += (isPremium() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getSeatSelectionCode() != null) {
            _hashCode += getSeatSelectionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Seat.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Seat"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("avail");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Avail"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("group");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Group"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("premium");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Premium"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("seatSelectionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SeatSelectionCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("situations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Situations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Situation"));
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
