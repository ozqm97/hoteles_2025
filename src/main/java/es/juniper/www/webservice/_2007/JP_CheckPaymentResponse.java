/**
 * JP_CheckPaymentResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CheckPaymentResponse  implements java.io.Serializable {
    private java.lang.String checkPaymentToken;

    private java.lang.String score;  // attribute

    private java.lang.String status;  // attribute

    private boolean isFraud;  // attribute

    public JP_CheckPaymentResponse() {
    }

    public JP_CheckPaymentResponse(
           java.lang.String checkPaymentToken,
           java.lang.String score,
           java.lang.String status,
           boolean isFraud) {
           this.checkPaymentToken = checkPaymentToken;
           this.score = score;
           this.status = status;
           this.isFraud = isFraud;
    }


    /**
     * Gets the checkPaymentToken value for this JP_CheckPaymentResponse.
     * 
     * @return checkPaymentToken
     */
    public java.lang.String getCheckPaymentToken() {
        return checkPaymentToken;
    }


    /**
     * Sets the checkPaymentToken value for this JP_CheckPaymentResponse.
     * 
     * @param checkPaymentToken
     */
    public void setCheckPaymentToken(java.lang.String checkPaymentToken) {
        this.checkPaymentToken = checkPaymentToken;
    }


    /**
     * Gets the score value for this JP_CheckPaymentResponse.
     * 
     * @return score
     */
    public java.lang.String getScore() {
        return score;
    }


    /**
     * Sets the score value for this JP_CheckPaymentResponse.
     * 
     * @param score
     */
    public void setScore(java.lang.String score) {
        this.score = score;
    }


    /**
     * Gets the status value for this JP_CheckPaymentResponse.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_CheckPaymentResponse.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }


    /**
     * Gets the isFraud value for this JP_CheckPaymentResponse.
     * 
     * @return isFraud
     */
    public boolean isIsFraud() {
        return isFraud;
    }


    /**
     * Sets the isFraud value for this JP_CheckPaymentResponse.
     * 
     * @param isFraud
     */
    public void setIsFraud(boolean isFraud) {
        this.isFraud = isFraud;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CheckPaymentResponse)) return false;
        JP_CheckPaymentResponse other = (JP_CheckPaymentResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.checkPaymentToken==null && other.getCheckPaymentToken()==null) || 
             (this.checkPaymentToken!=null &&
              this.checkPaymentToken.equals(other.getCheckPaymentToken()))) &&
            ((this.score==null && other.getScore()==null) || 
             (this.score!=null &&
              this.score.equals(other.getScore()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.isFraud == other.isIsFraud();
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
        if (getCheckPaymentToken() != null) {
            _hashCode += getCheckPaymentToken().hashCode();
        }
        if (getScore() != null) {
            _hashCode += getScore().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += (isIsFraud() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CheckPaymentResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentResponse"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("score");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Score"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isFraud");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsFraud"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkPaymentToken");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentToken"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
